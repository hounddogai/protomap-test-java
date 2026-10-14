package com.acme.finance.closeops.elimination.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination forecast. */
public record EliminationForecastValidator(List<EliminationForecastRule> rules) {
    public List<String> validate(EliminationForecast item) {
        List<String> problems = new ArrayList<>();
        for (EliminationForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
