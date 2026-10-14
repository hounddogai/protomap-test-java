package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched statutory return claim. */
public record BatchedStatutoryReturnClaimValidator(List<BatchedStatutoryReturnClaimRule> rules) {
    public List<String> validate(BatchedStatutoryReturnClaim item) {
        List<String> problems = new ArrayList<>();
        for (BatchedStatutoryReturnClaimRule rule : rules) {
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

    public void requireValid(BatchedStatutoryReturnClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedStatutoryReturnClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedStatutoryReturnClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
