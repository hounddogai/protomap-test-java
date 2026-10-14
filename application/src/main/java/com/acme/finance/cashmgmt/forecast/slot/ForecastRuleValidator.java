package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast rule. */
public record ForecastRuleValidator(List<ForecastRuleRule> rules) {
    public List<String> validate(ForecastRule item) {
        List<String> problems = new ArrayList<>();
        for (ForecastRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
