package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation metric. */
public record AllocationMetricValidator(List<AllocationMetricRule> rules) {
    public List<String> validate(AllocationMetric item) {
        List<String> problems = new ArrayList<>();
        for (AllocationMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
