package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending filing forecast. */
public record PendingFilingForecastValidator(List<PendingFilingForecastRule> rules) {
    public List<String> validate(PendingFilingForecast item) {
        List<String> problems = new ArrayList<>();
        for (PendingFilingForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingFilingForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingFilingForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingFilingForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
