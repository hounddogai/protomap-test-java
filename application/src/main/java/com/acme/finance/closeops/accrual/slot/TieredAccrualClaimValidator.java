package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered accrual claim. */
public record TieredAccrualClaimValidator(List<TieredAccrualClaimRule> rules) {
    public List<String> validate(TieredAccrualClaim item) {
        List<String> problems = new ArrayList<>();
        for (TieredAccrualClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredAccrualClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredAccrualClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredAccrualClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
