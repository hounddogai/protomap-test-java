package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease rollup. */
public record LeaseRollupValidator(List<LeaseRollupRule> rules) {
    public List<String> validate(LeaseRollup item) {
        List<String> problems = new ArrayList<>();
        for (LeaseRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
