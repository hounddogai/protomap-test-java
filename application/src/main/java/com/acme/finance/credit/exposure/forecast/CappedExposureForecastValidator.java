package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped exposure forecast. */
public record CappedExposureForecastValidator(List<CappedExposureForecastRule> rules) {
    public List<String> validate(CappedExposureForecast item) {
        List<String> problems = new ArrayList<>();
        for (CappedExposureForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedExposureForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedExposureForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedExposureForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
