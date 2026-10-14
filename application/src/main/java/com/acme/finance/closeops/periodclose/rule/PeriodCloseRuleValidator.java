package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close rule. */
public record PeriodCloseRuleValidator(List<PeriodCloseRuleRule> rules) {
    public List<String> validate(PeriodCloseRule item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
