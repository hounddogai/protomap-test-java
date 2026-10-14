package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule group. */
public record PaymentScheduleGroupValidator(List<PaymentScheduleGroupRule> rules) {
    public List<String> validate(PaymentScheduleGroup item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentScheduleGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
