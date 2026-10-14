package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted exposure template. */
public record WeightedExposureTemplateValidator(List<WeightedExposureTemplateRule> rules) {
    public List<String> validate(WeightedExposureTemplate item) {
        List<String> problems = new ArrayList<>();
        for (WeightedExposureTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedExposureTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedExposureTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedExposureTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
