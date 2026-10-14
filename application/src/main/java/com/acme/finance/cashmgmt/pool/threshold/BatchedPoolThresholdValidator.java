package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched pool threshold. */
public record BatchedPoolThresholdValidator(List<BatchedPoolThresholdRule> rules) {
    public List<String> validate(BatchedPoolThreshold item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPoolThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedPoolThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPoolThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPoolThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
