package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary validation metric. */
public record PrimaryValidationMetricValidator(List<PrimaryValidationMetricRule> rules) {
    public List<String> validate(PrimaryValidationMetric item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryValidationMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryValidationMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryValidationMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryValidationMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
