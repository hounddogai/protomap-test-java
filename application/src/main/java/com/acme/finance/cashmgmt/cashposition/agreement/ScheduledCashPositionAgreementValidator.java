package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled cash position agreement. */
public record ScheduledCashPositionAgreementValidator(List<ScheduledCashPositionAgreementRule> rules) {
    public List<String> validate(ScheduledCashPositionAgreement item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledCashPositionAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledCashPositionAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledCashPositionAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledCashPositionAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
