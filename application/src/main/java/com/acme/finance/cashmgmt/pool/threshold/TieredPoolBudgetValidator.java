package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered pool budget. */
public record TieredPoolBudgetValidator(List<TieredPoolBudgetRule> rules) {
    public List<String> validate(TieredPoolBudget item) {
        List<String> problems = new ArrayList<>();
        for (TieredPoolBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPoolBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPoolBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPoolBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
