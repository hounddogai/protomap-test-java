package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal capital call reservation. */
public record SeasonalCapitalCallReservationValidator(List<SeasonalCapitalCallReservationRule> rules) {
    public List<String> validate(SeasonalCapitalCallReservation item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCapitalCallReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCapitalCallReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCapitalCallReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCapitalCallReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
