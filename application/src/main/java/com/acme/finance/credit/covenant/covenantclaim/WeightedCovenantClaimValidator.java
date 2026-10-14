package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted covenant claim. */
public record WeightedCovenantClaimValidator(List<WeightedCovenantClaimRule> rules) {
    public List<String> validate(WeightedCovenantClaim item) {
        List<String> problems = new ArrayList<>();
        for (WeightedCovenantClaimRule rule : rules) {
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

    public void requireValid(WeightedCovenantClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedCovenantClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedCovenantClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
