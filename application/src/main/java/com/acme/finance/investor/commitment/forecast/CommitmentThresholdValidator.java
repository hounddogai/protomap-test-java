package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment threshold. */
public record CommitmentThresholdValidator(List<CommitmentThresholdRule> rules) {
    public List<String> validate(CommitmentThreshold item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
