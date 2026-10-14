package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual rule. */
public record AccrualRuleValidator(List<AccrualRuleRule> rules) {
    public List<String> validate(AccrualRule item) {
        List<String> problems = new ArrayList<>();
        for (AccrualRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
