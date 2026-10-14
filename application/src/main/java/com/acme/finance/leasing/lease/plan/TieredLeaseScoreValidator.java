package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered lease score. */
public record TieredLeaseScoreValidator(List<TieredLeaseScoreRule> rules) {
    public List<String> validate(TieredLeaseScore item) {
        List<String> problems = new ArrayList<>();
        for (TieredLeaseScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredLeaseScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredLeaseScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredLeaseScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
