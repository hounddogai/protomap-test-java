package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual payment schedule entry. */
public record ManualPaymentScheduleEntryValidator(List<ManualPaymentScheduleEntryRule> rules) {
    public List<String> validate(ManualPaymentScheduleEntry item) {
        List<String> problems = new ArrayList<>();
        for (ManualPaymentScheduleEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualPaymentScheduleEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualPaymentScheduleEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualPaymentScheduleEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
