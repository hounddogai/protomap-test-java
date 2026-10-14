package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted payment schedule override. */
public record WeightedPaymentScheduleOverrideValidator(List<WeightedPaymentScheduleOverrideRule> rules) {
    public List<String> validate(WeightedPaymentScheduleOverride item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPaymentScheduleOverrideRule rule : rules) {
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

    public void requireValid(WeightedPaymentScheduleOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPaymentScheduleOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPaymentScheduleOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
