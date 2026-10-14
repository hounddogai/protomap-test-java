package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast quota. */
public record ForecastQuotaValidator(List<ForecastQuotaRule> rules) {
    public List<String> validate(ForecastQuota item) {
        List<String> problems = new ArrayList<>();
        for (ForecastQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
