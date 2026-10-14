package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive capital call forecast. */
public record AdaptiveCapitalCallForecastValidator(List<AdaptiveCapitalCallForecastRule> rules) {
    public List<String> validate(AdaptiveCapitalCallForecast item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveCapitalCallForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveCapitalCallForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveCapitalCallForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveCapitalCallForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
