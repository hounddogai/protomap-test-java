package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary payment schedule item. */
public record PrimaryPaymentScheduleItemValidator(List<PrimaryPaymentScheduleItemRule> rules) {
    public List<String> validate(PrimaryPaymentScheduleItem item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryPaymentScheduleItemRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryPaymentScheduleItem item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryPaymentScheduleItem> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryPaymentScheduleItem item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
