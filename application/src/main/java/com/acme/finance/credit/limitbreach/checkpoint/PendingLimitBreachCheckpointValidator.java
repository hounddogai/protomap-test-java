package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending limit breach checkpoint. */
public record PendingLimitBreachCheckpointValidator(List<PendingLimitBreachCheckpointRule> rules) {
    public List<String> validate(PendingLimitBreachCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (PendingLimitBreachCheckpointRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PendingLimitBreachCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingLimitBreachCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingLimitBreachCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
