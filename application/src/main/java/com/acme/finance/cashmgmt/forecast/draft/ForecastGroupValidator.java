package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast group. */
public record ForecastGroupValidator(List<ForecastGroupRule> rules) {
    public List<String> validate(ForecastGroup item) {
        List<String> problems = new ArrayList<>();
        for (ForecastGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
