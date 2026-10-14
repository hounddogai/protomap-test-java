package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease threshold. */
public record LeaseThresholdValidator(List<LeaseThresholdRule> rules) {
    public List<String> validate(LeaseThreshold item) {
        List<String> problems = new ArrayList<>();
        for (LeaseThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
