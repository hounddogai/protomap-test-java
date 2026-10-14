package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a policy breach forecast. */
public record PolicyBreachForecastValidator(List<PolicyBreachForecastRule> rules) {
    public List<String> validate(PolicyBreachForecast item) {
        List<String> problems = new ArrayList<>();
        for (PolicyBreachForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PolicyBreachForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PolicyBreachForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PolicyBreachForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
