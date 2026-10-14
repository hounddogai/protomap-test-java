package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled purchase card checkpoint. */
public record ScheduledPurchaseCardCheckpointValidator(List<ScheduledPurchaseCardCheckpointRule> rules) {
    public List<String> validate(ScheduledPurchaseCardCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPurchaseCardCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPurchaseCardCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPurchaseCardCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPurchaseCardCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
