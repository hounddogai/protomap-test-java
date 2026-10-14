package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered distribution budget. */
public record TieredDistributionBudgetValidator(List<TieredDistributionBudgetRule> rules) {
    public List<String> validate(TieredDistributionBudget item) {
        List<String> problems = new ArrayList<>();
        for (TieredDistributionBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredDistributionBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredDistributionBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredDistributionBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
