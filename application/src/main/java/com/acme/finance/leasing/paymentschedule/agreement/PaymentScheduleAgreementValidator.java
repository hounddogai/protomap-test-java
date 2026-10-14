package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule agreement. */
public record PaymentScheduleAgreementValidator(List<PaymentScheduleAgreementRule> rules) {
    public List<String> validate(PaymentScheduleAgreement item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentScheduleAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
