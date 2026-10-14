package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule estimate. */
public record PaymentScheduleEstimateValidator(List<PaymentScheduleEstimateRule> rules) {
    public List<String> validate(PaymentScheduleEstimate item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentScheduleEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
