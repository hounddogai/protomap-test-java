package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position bundle. */
public record CashPositionBundleValidator(List<CashPositionBundleRule> rules) {
    public List<String> validate(CashPositionBundle item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CashPositionBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
