package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched performance obligation cycle. */
public record BatchedPerformanceObligationCycleValidator(List<BatchedPerformanceObligationCycleRule> rules) {
    public List<String> validate(BatchedPerformanceObligationCycle item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPerformanceObligationCycleRule rule : rules) {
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

    public void requireValid(BatchedPerformanceObligationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPerformanceObligationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPerformanceObligationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
