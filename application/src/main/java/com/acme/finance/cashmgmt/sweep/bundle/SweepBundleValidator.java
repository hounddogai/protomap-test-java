package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep bundle. */
public record SweepBundleValidator(List<SweepBundleRule> rules) {
    public List<String> validate(SweepBundle item) {
        List<String> problems = new ArrayList<>();
        for (SweepBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
