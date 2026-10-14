package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global reconciliation cycle. */
public record GlobalReconciliationCycleValidator(List<GlobalReconciliationCycleRule> rules) {
    public List<String> validate(GlobalReconciliationCycle item) {
        List<String> problems = new ArrayList<>();
        for (GlobalReconciliationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalReconciliationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalReconciliationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalReconciliationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
