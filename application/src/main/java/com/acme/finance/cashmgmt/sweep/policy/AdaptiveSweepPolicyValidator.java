package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive sweep policy. */
public record AdaptiveSweepPolicyValidator(List<AdaptiveSweepPolicyRule> rules) {
    public List<String> validate(AdaptiveSweepPolicy item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveSweepPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveSweepPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveSweepPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveSweepPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
