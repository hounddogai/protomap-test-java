package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan budget. */
public record HeadcountPlanBudgetValidator(List<HeadcountPlanBudgetRule> rules) {
    public List<String> validate(HeadcountPlanBudget item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
