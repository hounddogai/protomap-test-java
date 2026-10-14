package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule snapshot. */
public record PaymentScheduleSnapshotValidator(List<PaymentScheduleSnapshotRule> rules) {
    public List<String> validate(PaymentScheduleSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleSnapshotRule rule : rules) {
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

    public void requireValid(PaymentScheduleSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
