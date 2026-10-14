package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal pool metric. */
public record SeasonalPoolMetricValidator(List<SeasonalPoolMetricRule> rules) {
    public List<String> validate(SeasonalPoolMetric item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPoolMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPoolMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPoolMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPoolMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
