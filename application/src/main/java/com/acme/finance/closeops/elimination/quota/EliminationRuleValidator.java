package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination rule. */
public record EliminationRuleValidator(List<EliminationRuleRule> rules) {
    public List<String> validate(EliminationRule item) {
        List<String> problems = new ArrayList<>();
        for (EliminationRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
