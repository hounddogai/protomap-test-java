package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional distribution forecast. */
public record RegionalDistributionForecastValidator(List<RegionalDistributionForecastRule> rules) {
    public List<String> validate(RegionalDistributionForecast item) {
        List<String> problems = new ArrayList<>();
        for (RegionalDistributionForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalDistributionForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalDistributionForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalDistributionForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
