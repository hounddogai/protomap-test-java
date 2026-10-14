package com.acme.finance.leasing.lease.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease score. */
public record LeaseScoreValidator(List<LeaseScoreRule> rules) {
    public List<String> validate(LeaseScore item) {
        List<String> problems = new ArrayList<>();
        for (LeaseScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
