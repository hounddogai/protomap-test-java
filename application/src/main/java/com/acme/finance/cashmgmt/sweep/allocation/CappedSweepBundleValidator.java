package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped sweep bundle. */
public record CappedSweepBundleValidator(List<CappedSweepBundleRule> rules) {
    public List<String> validate(CappedSweepBundle item) {
        List<String> problems = new ArrayList<>();
        for (CappedSweepBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedSweepBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedSweepBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedSweepBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
