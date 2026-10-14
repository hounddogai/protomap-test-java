package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation budget. */
public record ReconciliationBudgetValidator(List<ReconciliationBudgetRule> rules) {
    public List<String> validate(ReconciliationBudget item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
