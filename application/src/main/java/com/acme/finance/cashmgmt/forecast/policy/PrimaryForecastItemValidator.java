package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary forecast item. */
public record PrimaryForecastItemValidator(List<PrimaryForecastItemRule> rules) {
    public List<String> validate(PrimaryForecastItem item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryForecastItemRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryForecastItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryForecastItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryForecastItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
