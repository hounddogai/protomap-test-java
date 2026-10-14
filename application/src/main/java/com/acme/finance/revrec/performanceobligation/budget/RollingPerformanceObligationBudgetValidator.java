package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling performance obligation budget. */
public record RollingPerformanceObligationBudgetValidator(List<RollingPerformanceObligationBudgetRule> rules) {
    public List<String> validate(RollingPerformanceObligationBudget item) {
        List<String> problems = new ArrayList<>();
        for (RollingPerformanceObligationBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingPerformanceObligationBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingPerformanceObligationBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingPerformanceObligationBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
