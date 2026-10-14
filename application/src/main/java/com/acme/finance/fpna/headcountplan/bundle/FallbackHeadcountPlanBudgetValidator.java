package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback headcount plan budget. */
public record FallbackHeadcountPlanBudgetValidator(List<FallbackHeadcountPlanBudgetRule> rules) {
    public List<String> validate(FallbackHeadcountPlanBudget item) {
        List<String> problems = new ArrayList<>();
        for (FallbackHeadcountPlanBudgetRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(FallbackHeadcountPlanBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackHeadcountPlanBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackHeadcountPlanBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
