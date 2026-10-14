package com.acme.finance.investor.commitment.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment metric. */
public record CommitmentMetricValidator(List<CommitmentMetricRule> rules) {
    public List<String> validate(CommitmentMetric item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
