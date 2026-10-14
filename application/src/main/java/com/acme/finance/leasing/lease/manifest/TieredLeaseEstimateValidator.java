package com.acme.finance.leasing.lease.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered lease estimate. */
public record TieredLeaseEstimateValidator(List<TieredLeaseEstimateRule> rules) {
    public List<String> validate(TieredLeaseEstimate item) {
        List<String> problems = new ArrayList<>();
        for (TieredLeaseEstimateRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(TieredLeaseEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredLeaseEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredLeaseEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
