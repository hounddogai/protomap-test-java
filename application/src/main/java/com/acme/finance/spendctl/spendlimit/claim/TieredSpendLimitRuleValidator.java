package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered spend limit rule. */
public record TieredSpendLimitRuleValidator(List<TieredSpendLimitRuleRule> rules) {
    public List<String> validate(TieredSpendLimitRule item) {
        List<String> problems = new ArrayList<>();
        for (TieredSpendLimitRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredSpendLimitRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredSpendLimitRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredSpendLimitRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
