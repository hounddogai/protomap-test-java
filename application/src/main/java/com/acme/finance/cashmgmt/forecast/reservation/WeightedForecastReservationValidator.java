package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted forecast reservation. */
public record WeightedForecastReservationValidator(List<WeightedForecastReservationRule> rules) {
    public List<String> validate(WeightedForecastReservation item) {
        List<String> problems = new ArrayList<>();
        for (WeightedForecastReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedForecastReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedForecastReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedForecastReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
