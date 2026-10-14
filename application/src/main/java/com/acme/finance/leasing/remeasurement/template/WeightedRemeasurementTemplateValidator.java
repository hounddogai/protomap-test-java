package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted remeasurement template. */
public record WeightedRemeasurementTemplateValidator(List<WeightedRemeasurementTemplateRule> rules) {
    public List<String> validate(WeightedRemeasurementTemplate item) {
        List<String> problems = new ArrayList<>();
        for (WeightedRemeasurementTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedRemeasurementTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedRemeasurementTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedRemeasurementTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
