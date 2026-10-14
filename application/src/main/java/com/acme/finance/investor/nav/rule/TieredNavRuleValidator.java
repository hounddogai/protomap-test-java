package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered nav rule. */
public record TieredNavRuleValidator(List<TieredNavRuleRule> rules) {
    public List<String> validate(TieredNavRule item) {
        List<String> problems = new ArrayList<>();
        for (TieredNavRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredNavRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredNavRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredNavRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
