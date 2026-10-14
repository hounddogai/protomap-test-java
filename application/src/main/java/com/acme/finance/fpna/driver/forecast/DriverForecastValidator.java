package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a driver forecast. */
public record DriverForecastValidator(List<DriverForecastRule> rules) {
    public List<String> validate(DriverForecast item) {
        List<String> problems = new ArrayList<>();
        for (DriverForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DriverForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DriverForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DriverForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
