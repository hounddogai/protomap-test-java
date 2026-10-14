package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return budget. */
public record TaxReturnBudgetValidator(List<TaxReturnBudgetRule> rules) {
    public List<String> validate(TaxReturnBudget item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
