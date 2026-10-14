package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient remeasurement forecast. */
public record LenientRemeasurementForecastValidator(List<LenientRemeasurementForecastRule> rules) {
    public List<String> validate(LenientRemeasurementForecast item) {
        List<String> problems = new ArrayList<>();
        for (LenientRemeasurementForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientRemeasurementForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientRemeasurementForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientRemeasurementForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
