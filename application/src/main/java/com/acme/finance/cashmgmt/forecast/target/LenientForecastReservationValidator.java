package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient forecast reservation. */
public record LenientForecastReservationValidator(List<LenientForecastReservationRule> rules) {
    public List<String> validate(LenientForecastReservation item) {
        List<String> problems = new ArrayList<>();
        for (LenientForecastReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientForecastReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientForecastReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientForecastReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
