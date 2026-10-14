package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule forecast. */
public record ScheduleForecastValidator(List<ScheduleForecastRule> rules) {
    public List<String> validate(ScheduleForecast item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
