package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool estimate. */
public record PoolEstimateValidator(List<PoolEstimateRule> rules) {
    public List<String> validate(PoolEstimate item) {
        List<String> problems = new ArrayList<>();
        for (PoolEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
