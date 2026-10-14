package com.acme.finance.cashmgmt.forecast.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast exception. */
public record ForecastExceptionValidator(List<ForecastExceptionRule> rules) {
    public List<String> validate(ForecastException item) {
        List<String> problems = new ArrayList<>();
        for (ForecastExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
