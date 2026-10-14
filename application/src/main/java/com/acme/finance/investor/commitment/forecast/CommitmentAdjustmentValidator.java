package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a commitment adjustment. */
public record CommitmentAdjustmentValidator(List<CommitmentAdjustmentRule> rules) {
    public List<String> validate(CommitmentAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (CommitmentAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CommitmentAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CommitmentAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CommitmentAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
