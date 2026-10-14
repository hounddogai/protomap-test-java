package com.acme.finance.spendctl.policybreach.breachmetric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a policy breach budget. */
public record PolicyBreachBudgetValidator(List<PolicyBreachBudgetRule> rules) {
    public List<String> validate(PolicyBreachBudget item) {
        List<String> problems = new ArrayList<>();
        for (PolicyBreachBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PolicyBreachBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PolicyBreachBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PolicyBreachBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
