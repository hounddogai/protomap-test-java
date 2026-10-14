package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment score. */
public record CommitmentScoreValidator(List<CommitmentScoreRule> rules) {
    public List<String> validate(CommitmentScore item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
