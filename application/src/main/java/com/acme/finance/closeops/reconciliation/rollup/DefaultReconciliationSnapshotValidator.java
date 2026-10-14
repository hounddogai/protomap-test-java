package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default reconciliation snapshot. */
public record DefaultReconciliationSnapshotValidator(List<DefaultReconciliationSnapshotRule> rules) {
    public List<String> validate(DefaultReconciliationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (DefaultReconciliationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultReconciliationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultReconciliationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultReconciliationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
