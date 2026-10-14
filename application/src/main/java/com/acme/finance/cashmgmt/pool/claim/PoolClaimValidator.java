package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool claim. */
public record PoolClaimValidator(List<PoolClaimRule> rules) {
    public List<String> validate(PoolClaim item) {
        List<String> problems = new ArrayList<>();
        for (PoolClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
