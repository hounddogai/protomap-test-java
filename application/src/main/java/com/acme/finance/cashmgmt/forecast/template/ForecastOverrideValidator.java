package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast override. */
public record ForecastOverrideValidator(List<ForecastOverrideRule> rules) {
    public List<String> validate(ForecastOverride item) {
        List<String> problems = new ArrayList<>();
        for (ForecastOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
