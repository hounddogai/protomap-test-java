package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual reservation. */
public record AccrualReservationValidator(List<AccrualReservationRule> rules) {
    public List<String> validate(AccrualReservation item) {
        List<String> problems = new ArrayList<>();
        for (AccrualReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
