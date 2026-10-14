package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool budget. */
public record PoolBudgetValidator(List<PoolBudgetRule> rules) {
    public List<String> validate(PoolBudget item) {
        List<String> problems = new ArrayList<>();
        for (PoolBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
