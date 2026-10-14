package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule policy. */
public record PaymentSchedulePolicyValidator(List<PaymentSchedulePolicyRule> rules) {
    public List<String> validate(PaymentSchedulePolicy item) {
        List<String> problems = new ArrayList<>();
        for (PaymentSchedulePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentSchedulePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentSchedulePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentSchedulePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
