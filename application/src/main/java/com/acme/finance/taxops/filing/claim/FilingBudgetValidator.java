package com.acme.finance.taxops.filing.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing budget. */
public record FilingBudgetValidator(List<FilingBudgetRule> rules) {
    public List<String> validate(FilingBudget item) {
        List<String> problems = new ArrayList<>();
        for (FilingBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
