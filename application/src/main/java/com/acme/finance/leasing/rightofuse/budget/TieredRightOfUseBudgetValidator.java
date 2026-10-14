package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered right of use budget. */
public record TieredRightOfUseBudgetValidator(List<TieredRightOfUseBudgetRule> rules) {
    public List<String> validate(TieredRightOfUseBudget item) {
        List<String> problems = new ArrayList<>();
        for (TieredRightOfUseBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredRightOfUseBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredRightOfUseBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredRightOfUseBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
