package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast allocation. */
public record ForecastAllocationValidator(List<ForecastAllocationRule> rules) {
    public List<String> validate(ForecastAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ForecastAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
