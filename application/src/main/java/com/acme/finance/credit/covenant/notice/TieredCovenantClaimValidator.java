package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered covenant claim. */
public record TieredCovenantClaimValidator(List<TieredCovenantClaimRule> rules) {
    public List<String> validate(TieredCovenantClaim item) {
        List<String> problems = new ArrayList<>();
        for (TieredCovenantClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredCovenantClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredCovenantClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredCovenantClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
