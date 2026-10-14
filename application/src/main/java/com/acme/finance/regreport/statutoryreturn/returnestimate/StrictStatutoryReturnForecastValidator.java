package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict statutory return forecast. */
public record StrictStatutoryReturnForecastValidator(List<StrictStatutoryReturnForecastRule> rules) {
    public List<String> validate(StrictStatutoryReturnForecast item) {
        List<String> problems = new ArrayList<>();
        for (StrictStatutoryReturnForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictStatutoryReturnForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictStatutoryReturnForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictStatutoryReturnForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
