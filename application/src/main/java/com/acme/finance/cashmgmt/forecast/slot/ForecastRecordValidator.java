package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a forecast record. */
public record ForecastRecordValidator(List<ForecastRecordRule> rules) {
    public List<String> validate(ForecastRecord item) {
        List<String> problems = new ArrayList<>();
        for (ForecastRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ForecastRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ForecastRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ForecastRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
