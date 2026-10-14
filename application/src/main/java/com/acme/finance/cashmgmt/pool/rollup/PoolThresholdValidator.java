package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool threshold. */
public record PoolThresholdValidator(List<PoolThresholdRule> rules) {
    public List<String> validate(PoolThreshold item) {
        List<String> problems = new ArrayList<>();
        for (PoolThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
