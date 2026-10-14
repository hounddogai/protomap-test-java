package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending commitment window. */
public record PendingCommitmentWindowValidator(List<PendingCommitmentWindowRule> rules) {
    public List<String> validate(PendingCommitmentWindow item) {
        List<String> problems = new ArrayList<>();
        for (PendingCommitmentWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCommitmentWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCommitmentWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCommitmentWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
