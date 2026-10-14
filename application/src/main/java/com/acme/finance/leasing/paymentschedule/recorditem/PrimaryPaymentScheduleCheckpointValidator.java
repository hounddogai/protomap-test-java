package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary payment schedule checkpoint. */
public record PrimaryPaymentScheduleCheckpointValidator(List<PrimaryPaymentScheduleCheckpointRule> rules) {
    public List<String> validate(PrimaryPaymentScheduleCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryPaymentScheduleCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryPaymentScheduleCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryPaymentScheduleCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryPaymentScheduleCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
