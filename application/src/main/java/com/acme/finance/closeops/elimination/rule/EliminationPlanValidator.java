package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination plan. */
public record EliminationPlanValidator(List<EliminationPlanRule> rules) {
    public List<String> validate(EliminationPlan item) {
        List<String> problems = new ArrayList<>();
        for (EliminationPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
