package com.acme.finance.cashmgmt.sweep.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted sweep forecast. */
public record WeightedSweepForecastValidator(List<WeightedSweepForecastRule> rules) {
    public List<String> validate(WeightedSweepForecast item) {
        List<String> problems = new ArrayList<>();
        for (WeightedSweepForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedSweepForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedSweepForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedSweepForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
