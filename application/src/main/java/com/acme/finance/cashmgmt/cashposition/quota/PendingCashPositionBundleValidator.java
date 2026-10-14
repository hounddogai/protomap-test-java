package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending cash position bundle. */
public record PendingCashPositionBundleValidator(List<PendingCashPositionBundleRule> rules) {
    public List<String> validate(PendingCashPositionBundle item) {
        List<String> problems = new ArrayList<>();
        for (PendingCashPositionBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCashPositionBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCashPositionBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCashPositionBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
