package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled sweep policy. */
public record ScheduledSweepPolicyValidator(List<ScheduledSweepPolicyRule> rules) {
    public List<String> validate(ScheduledSweepPolicy item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledSweepPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledSweepPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledSweepPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledSweepPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
