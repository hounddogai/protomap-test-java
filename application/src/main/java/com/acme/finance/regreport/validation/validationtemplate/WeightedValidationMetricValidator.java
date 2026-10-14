package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted validation metric. */
public record WeightedValidationMetricValidator(List<WeightedValidationMetricRule> rules) {
    public List<String> validate(WeightedValidationMetric item) {
        List<String> problems = new ArrayList<>();
        for (WeightedValidationMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedValidationMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedValidationMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedValidationMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
