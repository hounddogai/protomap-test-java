package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position score. */
public record CashPositionScoreValidator(List<CashPositionScoreRule> rules) {
    public List<String> validate(CashPositionScore item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
