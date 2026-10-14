package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary elimination cycle. */
public record PrimaryEliminationCycleValidator(List<PrimaryEliminationCycleRule> rules) {
    public List<String> validate(PrimaryEliminationCycle item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryEliminationCycleRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PrimaryEliminationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryEliminationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryEliminationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
