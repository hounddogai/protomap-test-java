package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule score. */
public record PaymentScheduleScoreValidator(List<PaymentScheduleScoreRule> rules) {
    public List<String> validate(PaymentScheduleScore item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentScheduleScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
