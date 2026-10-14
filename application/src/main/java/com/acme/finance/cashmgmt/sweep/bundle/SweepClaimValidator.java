package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep claim. */
public record SweepClaimValidator(List<SweepClaimRule> rules) {
    public List<String> validate(SweepClaim item) {
        List<String> problems = new ArrayList<>();
        for (SweepClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
