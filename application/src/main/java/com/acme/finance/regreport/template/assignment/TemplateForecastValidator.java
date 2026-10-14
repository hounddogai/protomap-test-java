package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template forecast. */
public record TemplateForecastValidator(List<TemplateForecastRule> rules) {
    public List<String> validate(TemplateForecast item) {
        List<String> problems = new ArrayList<>();
        for (TemplateForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
