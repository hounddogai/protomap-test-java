package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched payment schedule reservation. */
public record BatchedPaymentScheduleReservationValidator(List<BatchedPaymentScheduleReservationRule> rules) {
    public List<String> validate(BatchedPaymentScheduleReservation item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPaymentScheduleReservationRule rule : rules) {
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

    public void requireValid(BatchedPaymentScheduleReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPaymentScheduleReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPaymentScheduleReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
