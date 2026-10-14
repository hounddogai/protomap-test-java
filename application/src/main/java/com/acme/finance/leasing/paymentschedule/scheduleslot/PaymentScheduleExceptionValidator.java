package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule exception. */
public record PaymentScheduleExceptionValidator(List<PaymentScheduleExceptionRule> rules) {
    public List<String> validate(PaymentScheduleException item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentScheduleException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
