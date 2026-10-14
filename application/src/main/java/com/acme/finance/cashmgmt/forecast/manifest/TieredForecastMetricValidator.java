package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered forecast metric. */
public record TieredForecastMetricValidator(List<TieredForecastMetricRule> rules) {
    public List<String> validate(TieredForecastMetric item) {
        List<String> problems = new ArrayList<>();
        for (TieredForecastMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredForecastMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredForecastMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredForecastMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
