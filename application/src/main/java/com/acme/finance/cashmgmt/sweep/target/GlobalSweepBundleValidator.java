package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global sweep bundle. */
public record GlobalSweepBundleValidator(List<GlobalSweepBundleRule> rules) {
    public List<String> validate(GlobalSweepBundle item) {
        List<String> problems = new ArrayList<>();
        for (GlobalSweepBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalSweepBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalSweepBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalSweepBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
