package com.acme.finance.leasing.lease.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lease budget. */
public record LeaseBudgetValidator(List<LeaseBudgetRule> rules) {
    public List<String> validate(LeaseBudget item) {
        List<String> problems = new ArrayList<>();
        for (LeaseBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LeaseBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LeaseBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LeaseBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
