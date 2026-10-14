package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a cash position snapshot. */
public record CashPositionSnapshotValidator(List<CashPositionSnapshotRule> rules) {
    public List<String> validate(CashPositionSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (CashPositionSnapshotRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(CashPositionSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CashPositionSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CashPositionSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
