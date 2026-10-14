package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global cash position snapshot. */
public record GlobalCashPositionSnapshotValidator(List<GlobalCashPositionSnapshotRule> rules) {
    public List<String> validate(GlobalCashPositionSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (GlobalCashPositionSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalCashPositionSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalCashPositionSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalCashPositionSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
