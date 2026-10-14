package com.acme.finance.cashmgmt.pool.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool metric. */
public record PoolMetricValidator(List<PoolMetricRule> rules) {
    public List<String> validate(PoolMetric item) {
        List<String> problems = new ArrayList<>();
        for (PoolMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
