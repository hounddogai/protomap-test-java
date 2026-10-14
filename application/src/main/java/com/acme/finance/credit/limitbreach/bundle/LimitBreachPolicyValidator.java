package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach policy. */
public record LimitBreachPolicyValidator(List<LimitBreachPolicyRule> rules) {
    public List<String> validate(LimitBreachPolicy item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
