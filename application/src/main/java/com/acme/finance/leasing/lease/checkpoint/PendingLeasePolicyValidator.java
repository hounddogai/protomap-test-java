package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending lease policy. */
public record PendingLeasePolicyValidator(List<PendingLeasePolicyRule> rules) {
    public List<String> validate(PendingLeasePolicy item) {
        List<String> problems = new ArrayList<>();
        for (PendingLeasePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingLeasePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingLeasePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingLeasePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
