package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary filing metric. */
public record PrimaryFilingMetricValidator(List<PrimaryFilingMetricRule> rules) {
    public List<String> validate(PrimaryFilingMetric item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryFilingMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryFilingMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryFilingMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryFilingMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
