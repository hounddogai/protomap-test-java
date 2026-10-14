package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled commitment threshold. */
public record ScheduledCommitmentThresholdValidator(List<ScheduledCommitmentThresholdRule> rules) {
    public List<String> validate(ScheduledCommitmentThreshold item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledCommitmentThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledCommitmentThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledCommitmentThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledCommitmentThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
