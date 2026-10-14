package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered deferral forecast. */
public record TieredDeferralForecastValidator(List<TieredDeferralForecastRule> rules) {
    public List<String> validate(TieredDeferralForecast item) {
        List<String> problems = new ArrayList<>();
        for (TieredDeferralForecastRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(TieredDeferralForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredDeferralForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredDeferralForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
