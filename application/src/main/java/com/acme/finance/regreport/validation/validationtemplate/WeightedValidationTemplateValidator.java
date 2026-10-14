package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted validation template. */
public record WeightedValidationTemplateValidator(List<WeightedValidationTemplateRule> rules) {
    public List<String> validate(WeightedValidationTemplate item) {
        List<String> problems = new ArrayList<>();
        for (WeightedValidationTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedValidationTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedValidationTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedValidationTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
