package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default accrual rule. */
public record DefaultAccrualRuleValidator(List<DefaultAccrualRuleRule> rules) {
    public List<String> validate(DefaultAccrualRule item) {
        List<String> problems = new ArrayList<>();
        for (DefaultAccrualRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultAccrualRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultAccrualRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultAccrualRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
