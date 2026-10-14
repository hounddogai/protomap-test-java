package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal cash position rule. */
public record SeasonalCashPositionRuleValidator(List<SeasonalCashPositionRuleRule> rules) {
    public List<String> validate(SeasonalCashPositionRule item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCashPositionRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCashPositionRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCashPositionRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCashPositionRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
