package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted amortization reservation. */
public record WeightedAmortizationReservationValidator(List<WeightedAmortizationReservationRule> rules) {
    public List<String> validate(WeightedAmortizationReservation item) {
        List<String> problems = new ArrayList<>();
        for (WeightedAmortizationReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedAmortizationReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedAmortizationReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedAmortizationReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
