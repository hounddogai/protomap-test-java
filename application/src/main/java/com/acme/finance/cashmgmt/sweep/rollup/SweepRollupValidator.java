package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep rollup. */
public record SweepRollupValidator(List<SweepRollupRule> rules) {
    public List<String> validate(SweepRollup item) {
        List<String> problems = new ArrayList<>();
        for (SweepRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
