package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast item. */
public record ForecastItemValidator(List<ForecastItemRule> rules) {
    public List<String> validate(ForecastItem item) {
        List<String> problems = new ArrayList<>();
        for (ForecastItemRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
