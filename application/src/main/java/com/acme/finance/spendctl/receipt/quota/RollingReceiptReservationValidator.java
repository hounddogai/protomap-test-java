package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling receipt reservation. */
public record RollingReceiptReservationValidator(List<RollingReceiptReservationRule> rules) {
    public List<String> validate(RollingReceiptReservation item) {
        List<String> problems = new ArrayList<>();
        for (RollingReceiptReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingReceiptReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingReceiptReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingReceiptReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
