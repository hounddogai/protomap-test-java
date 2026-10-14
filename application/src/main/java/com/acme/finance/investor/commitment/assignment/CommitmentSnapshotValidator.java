package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment snapshot. */
public record CommitmentSnapshotValidator(List<CommitmentSnapshotRule> rules) {
    public List<String> validate(CommitmentSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
