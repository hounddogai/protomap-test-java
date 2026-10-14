package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a variance budget. */
public record VarianceBudgetValidator(List<VarianceBudgetRule> rules) {
    public List<String> validate(VarianceBudget item) {
        List<String> problems = new ArrayList<>();
        for (VarianceBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(VarianceBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<VarianceBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (VarianceBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
