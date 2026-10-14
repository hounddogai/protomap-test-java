package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast target. */
public record ForecastTargetValidator(List<ForecastTargetRule> rules) {
    public List<String> validate(ForecastTarget item) {
        List<String> problems = new ArrayList<>();
        for (ForecastTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
