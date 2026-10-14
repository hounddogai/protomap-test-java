package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation forecast. */
public record ValidationForecastValidator(List<ValidationForecastRule> rules) {
    public List<String> validate(ValidationForecast item) {
        List<String> problems = new ArrayList<>();
        for (ValidationForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ValidationForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
