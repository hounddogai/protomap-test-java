package com.acme.finance.revrec.deferral.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a deferral forecast. */
public record DeferralForecastValidator(List<DeferralForecastRule> rules) {
    public List<String> validate(DeferralForecast item) {
        List<String> problems = new ArrayList<>();
        for (DeferralForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DeferralForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DeferralForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DeferralForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
