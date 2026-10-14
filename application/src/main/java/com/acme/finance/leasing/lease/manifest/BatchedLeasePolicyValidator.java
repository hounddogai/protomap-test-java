package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched lease policy. */
public record BatchedLeasePolicyValidator(List<BatchedLeasePolicyRule> rules) {
    public List<String> validate(BatchedLeasePolicy item) {
        List<String> problems = new ArrayList<>();
        for (BatchedLeasePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedLeasePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedLeasePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedLeasePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
