package com.acme.finance.taxops.filing.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global filing forecast. */
public record GlobalFilingForecastValidator(List<GlobalFilingForecastRule> rules) {
    public List<String> validate(GlobalFilingForecast item) {
        List<String> problems = new ArrayList<>();
        for (GlobalFilingForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalFilingForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalFilingForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalFilingForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
