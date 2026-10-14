package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal forecast. */
public record RenewalForecastValidator(List<RenewalForecastRule> rules) {
    public List<String> validate(RenewalForecast item) {
        List<String> problems = new ArrayList<>();
        for (RenewalForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
