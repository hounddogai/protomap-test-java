package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted spend limit rule. */
public record WeightedSpendLimitRuleValidator(List<WeightedSpendLimitRuleRule> rules) {
    public List<String> validate(WeightedSpendLimitRule item) {
        List<String> problems = new ArrayList<>();
        for (WeightedSpendLimitRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedSpendLimitRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedSpendLimitRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedSpendLimitRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
