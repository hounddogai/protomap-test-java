package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending plan version budget. */
public record PendingPlanVersionBudgetValidator(List<PendingPlanVersionBudgetRule> rules) {
    public List<String> validate(PendingPlanVersionBudget item) {
        List<String> problems = new ArrayList<>();
        for (PendingPlanVersionBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingPlanVersionBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingPlanVersionBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingPlanVersionBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
