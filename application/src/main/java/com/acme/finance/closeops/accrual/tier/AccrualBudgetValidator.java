package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual budget. */
public record AccrualBudgetValidator(List<AccrualBudgetRule> rules) {
    public List<String> validate(AccrualBudget item) {
        List<String> problems = new ArrayList<>();
        for (AccrualBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
