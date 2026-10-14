package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position tier. */
public record CashPositionTierValidator(List<CashPositionTierRule> rules) {
    public List<String> validate(CashPositionTier item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
