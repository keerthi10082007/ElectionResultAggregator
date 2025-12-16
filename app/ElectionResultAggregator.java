package app;

import java.util.*;
import entity.*;
import io.CSVLoader;

public class ElectionResultAggregator {

    public static void main(String[] args) throws Exception {

        CSVLoader loader = new CSVLoader();
        List<ConstituencySummary> results =
                loader.load("votes.csv");

        Map<String, Integer> overallVotes = new HashMap<>();

        for (ConstituencySummary r : results) {

            System.out.println("Constituency: " + r.constituency);

            String winner = "";
            int max = 0, second = 0;

            for (var e : r.partyVotes.entrySet()) {

                System.out.println("  " + e.getKey() + ": " + e.getValue());
                overallVotes.merge(
                    e.getKey(),
                    e.getValue(),
                    Integer::sum
                );

                if (e.getValue() > max) {
                    second = max;
                    max = e.getValue();
                    winner = e.getKey();
                } 
                else if (e.getValue() > second) {
                    second = e.getValue();
                }
            }

            double turnout =
                (r.totalVotes * 100.0) / r.registered;

            System.out.printf("Turnout: %.2f%%\n", turnout);
            System.out.println("Winner: " + winner);
            System.out.println("Margin: " + (max - second));
            System.out.println("--------");
        }

        String overallWinner =
            Collections.max(
                overallVotes.entrySet(),
                Map.Entry.comparingByValue()
            ).getKey();

        System.out.println(
            "Overall Winner: " + overallWinner +
            " with " + overallVotes.get(overallWinner) + " votes"
        );
    }
}