package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered sweep cycle. */
public record TieredSweepCycleValidator(List<TieredSweepCycleRule> rules) {
    public List<String> validate(TieredSweepCycle item) {
        List<String> problems = new ArrayList<>();
        for (TieredSweepCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredSweepCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredSweepCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredSweepCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
