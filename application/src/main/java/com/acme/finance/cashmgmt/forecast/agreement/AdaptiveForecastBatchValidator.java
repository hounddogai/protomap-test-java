package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive forecast batch. */
public record AdaptiveForecastBatchValidator(List<AdaptiveForecastBatchRule> rules) {
    public List<String> validate(AdaptiveForecastBatch item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveForecastBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveForecastBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveForecastBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveForecastBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
