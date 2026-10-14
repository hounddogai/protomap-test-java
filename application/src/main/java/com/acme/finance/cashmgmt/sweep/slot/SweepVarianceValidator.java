package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep variance. */
public record SweepVarianceValidator(List<SweepVarianceRule> rules) {
    public List<String> validate(SweepVariance item) {
        List<String> problems = new ArrayList<>();
        for (SweepVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
