package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled commitment snapshot. */
public record ScheduledCommitmentSnapshotValidator(List<ScheduledCommitmentSnapshotRule> rules) {
    public List<String> validate(ScheduledCommitmentSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledCommitmentSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledCommitmentSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledCommitmentSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledCommitmentSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
