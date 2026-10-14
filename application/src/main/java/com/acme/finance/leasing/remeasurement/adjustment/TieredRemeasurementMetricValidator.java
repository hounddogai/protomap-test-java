package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered remeasurement metric. */
public record TieredRemeasurementMetricValidator(List<TieredRemeasurementMetricRule> rules) {
    public List<String> validate(TieredRemeasurementMetric item) {
        List<String> problems = new ArrayList<>();
        for (TieredRemeasurementMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredRemeasurementMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredRemeasurementMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredRemeasurementMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
