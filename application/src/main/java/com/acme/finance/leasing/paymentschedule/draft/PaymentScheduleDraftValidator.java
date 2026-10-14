package com.acme.finance.leasing.paymentschedule.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a payment schedule draft. */
public record PaymentScheduleDraftValidator(List<PaymentScheduleDraftRule> rules) {
    public List<String> validate(PaymentScheduleDraft item) {
        List<String> problems = new ArrayList<>();
        for (PaymentScheduleDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PaymentScheduleDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PaymentScheduleDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PaymentScheduleDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
