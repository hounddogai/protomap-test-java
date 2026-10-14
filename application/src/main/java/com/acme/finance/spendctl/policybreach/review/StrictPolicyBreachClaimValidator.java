package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict policy breach claim. */
public record StrictPolicyBreachClaimValidator(List<StrictPolicyBreachClaimRule> rules) {
    public List<String> validate(StrictPolicyBreachClaim item) {
        List<String> problems = new ArrayList<>();
        for (StrictPolicyBreachClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPolicyBreachClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPolicyBreachClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPolicyBreachClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
