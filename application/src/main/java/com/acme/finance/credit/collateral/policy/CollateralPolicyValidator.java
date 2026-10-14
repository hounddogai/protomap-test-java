package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral policy. */
public record CollateralPolicyValidator(List<CollateralPolicyRule> rules) {
    public List<String> validate(CollateralPolicy item) {
        List<String> problems = new ArrayList<>();
        for (CollateralPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
