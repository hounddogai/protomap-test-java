package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional forecast milestone. */
public record RegionalForecastMilestoneValidator(List<RegionalForecastMilestoneRule> rules) {
    public List<String> validate(RegionalForecastMilestone item) {
        List<String> problems = new ArrayList<>();
        for (RegionalForecastMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalForecastMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalForecastMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalForecastMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
