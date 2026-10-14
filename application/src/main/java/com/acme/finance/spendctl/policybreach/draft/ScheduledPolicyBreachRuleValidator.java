package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled policy breach rule. */
public record ScheduledPolicyBreachRuleValidator(List<ScheduledPolicyBreachRuleRule> rules) {
    public List<String> validate(ScheduledPolicyBreachRule item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPolicyBreachRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPolicyBreachRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPolicyBreachRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPolicyBreachRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
