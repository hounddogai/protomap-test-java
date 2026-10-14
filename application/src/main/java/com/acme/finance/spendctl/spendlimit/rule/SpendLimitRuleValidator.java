package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a spend limit rule. */
public record SpendLimitRuleValidator(List<SpendLimitRuleRule> rules) {
    public List<String> validate(SpendLimitRule item) {
        List<String> problems = new ArrayList<>();
        for (SpendLimitRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SpendLimitRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SpendLimitRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SpendLimitRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
