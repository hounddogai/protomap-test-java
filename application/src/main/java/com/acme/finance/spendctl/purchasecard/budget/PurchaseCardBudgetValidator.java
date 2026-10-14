package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card budget. */
public record PurchaseCardBudgetValidator(List<PurchaseCardBudgetRule> rules) {
    public List<String> validate(PurchaseCardBudget item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
