package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient cash position rule. */
public record LenientCashPositionRuleValidator(List<LenientCashPositionRuleRule> rules) {
    public List<String> validate(LenientCashPositionRule item) {
        List<String> problems = new ArrayList<>();
        for (LenientCashPositionRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientCashPositionRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientCashPositionRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientCashPositionRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
