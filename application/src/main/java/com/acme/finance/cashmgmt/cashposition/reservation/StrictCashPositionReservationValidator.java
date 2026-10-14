package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict cash position reservation. */
public record StrictCashPositionReservationValidator(List<StrictCashPositionReservationRule> rules) {
    public List<String> validate(StrictCashPositionReservation item) {
        List<String> problems = new ArrayList<>();
        for (StrictCashPositionReservationRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(StrictCashPositionReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictCashPositionReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictCashPositionReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
