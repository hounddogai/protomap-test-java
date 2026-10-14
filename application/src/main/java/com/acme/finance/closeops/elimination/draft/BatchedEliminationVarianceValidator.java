package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched elimination variance. */
public record BatchedEliminationVarianceValidator(List<BatchedEliminationVarianceRule> rules) {
    public List<String> validate(BatchedEliminationVariance item) {
        List<String> problems = new ArrayList<>();
        for (BatchedEliminationVarianceRule rule : rules) {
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

    public void requireValid(BatchedEliminationVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedEliminationVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedEliminationVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
