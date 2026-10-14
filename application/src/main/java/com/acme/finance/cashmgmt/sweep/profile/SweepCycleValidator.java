package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep cycle. */
public record SweepCycleValidator(List<SweepCycleRule> rules) {
    public List<String> validate(SweepCycle item) {
        List<String> problems = new ArrayList<>();
        for (SweepCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
