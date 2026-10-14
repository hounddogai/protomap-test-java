package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version forecast. */
public record PlanVersionForecastValidator(List<PlanVersionForecastRule> rules) {
    public List<String> validate(PlanVersionForecast item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
