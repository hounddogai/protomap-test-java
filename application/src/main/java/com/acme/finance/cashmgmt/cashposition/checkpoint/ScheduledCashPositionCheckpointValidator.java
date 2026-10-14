package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled cash position checkpoint. */
public record ScheduledCashPositionCheckpointValidator(List<ScheduledCashPositionCheckpointRule> rules) {
    public List<String> validate(ScheduledCashPositionCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledCashPositionCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledCashPositionCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledCashPositionCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledCashPositionCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
