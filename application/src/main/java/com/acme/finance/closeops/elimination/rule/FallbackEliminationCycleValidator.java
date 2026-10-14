package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback elimination cycle. */
public record FallbackEliminationCycleValidator(List<FallbackEliminationCycleRule> rules) {
    public List<String> validate(FallbackEliminationCycle item) {
        List<String> problems = new ArrayList<>();
        for (FallbackEliminationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackEliminationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackEliminationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackEliminationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
