package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nav forecast. */
public record NavForecastValidator(List<NavForecastRule> rules) {
    public List<String> validate(NavForecast item) {
        List<String> problems = new ArrayList<>();
        for (NavForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NavForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NavForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NavForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
