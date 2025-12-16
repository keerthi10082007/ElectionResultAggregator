package io;

import entity.ConstituencySummary;
import java.nio.file.*;
import java.util.*;

public class CSVLoader {

    public List<ConstituencySummary> load(String file) throws Exception {

        List<ConstituencySummary> list = new ArrayList<>();
        List<String> lines = Files.readAllLines(Path.of(file));

        for (String line : lines) {

            String[] parts = line.split(",");

            ConstituencySummary cs = new ConstituencySummary();
            cs.constituency = parts[0].trim();
            cs.partyVotes = new HashMap<>();

            for (int i = 1; i < parts.length; i++) {

                String p = parts[i].trim();

                if (p.startsWith("Party")) {
                    String[] pv = p.split("=");
                    cs.partyVotes.put(
                        pv[0].toUpperCase(),
                        Integer.parseInt(pv[1])
                    );
                } 
                else if (p.startsWith("TotalVotes")) {
                    cs.totalVotes =
                        Integer.parseInt(p.split("=")[1]);
                } 
                else if (p.startsWith("Registered")) {
                    cs.registered =
                        Integer.parseInt(p.split("=")[1]);
                }
            }
            list.add(cs);
        }
        return list;
    }
}