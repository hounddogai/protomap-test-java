package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled forecast group. */
public record ScheduledForecastGroupValidator(List<ScheduledForecastGroupRule> rules) {
    public List<String> validate(ScheduledForecastGroup item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledForecastGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledForecastGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledForecastGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledForecastGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
