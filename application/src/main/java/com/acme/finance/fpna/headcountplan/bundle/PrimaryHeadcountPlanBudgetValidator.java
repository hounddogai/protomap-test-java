package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary headcount plan budget. */
public record PrimaryHeadcountPlanBudgetValidator(List<PrimaryHeadcountPlanBudgetRule> rules) {
    public List<String> validate(PrimaryHeadcountPlanBudget item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryHeadcountPlanBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryHeadcountPlanBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryHeadcountPlanBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryHeadcountPlanBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
