package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered policy breach score. */
public record TieredPolicyBreachScoreValidator(List<TieredPolicyBreachScoreRule> rules) {
    public List<String> validate(TieredPolicyBreachScore item) {
        List<String> problems = new ArrayList<>();
        for (TieredPolicyBreachScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPolicyBreachScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPolicyBreachScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPolicyBreachScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
