package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment assignment. */
public record CommitmentAssignmentValidator(List<CommitmentAssignmentRule> rules) {
    public List<String> validate(CommitmentAssignment item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
