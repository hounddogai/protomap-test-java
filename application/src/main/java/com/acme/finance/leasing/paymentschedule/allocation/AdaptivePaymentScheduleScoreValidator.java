package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive payment schedule score. */
public record AdaptivePaymentScheduleScoreValidator(List<AdaptivePaymentScheduleScoreRule> rules) {
    public List<String> validate(AdaptivePaymentScheduleScore item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePaymentScheduleScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptivePaymentScheduleScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePaymentScheduleScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePaymentScheduleScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
