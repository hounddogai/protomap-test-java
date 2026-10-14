package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched elimination claim. */
public record BatchedEliminationClaimValidator(List<BatchedEliminationClaimRule> rules) {
    public List<String> validate(BatchedEliminationClaim item) {
        List<String> problems = new ArrayList<>();
        for (BatchedEliminationClaimRule rule : rules) {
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

    public void requireValid(BatchedEliminationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedEliminationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedEliminationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
