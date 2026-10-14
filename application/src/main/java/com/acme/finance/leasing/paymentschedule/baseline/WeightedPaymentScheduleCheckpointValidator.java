package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted payment schedule checkpoint. */
public record WeightedPaymentScheduleCheckpointValidator(List<WeightedPaymentScheduleCheckpointRule> rules) {
    public List<String> validate(WeightedPaymentScheduleCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPaymentScheduleCheckpointRule rule : rules) {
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

    public void requireValid(WeightedPaymentScheduleCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPaymentScheduleCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPaymentScheduleCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
