package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict reconciliation window. */
public record StrictReconciliationWindowValidator(List<StrictReconciliationWindowRule> rules) {
    public List<String> validate(StrictReconciliationWindow item) {
        List<String> problems = new ArrayList<>();
        for (StrictReconciliationWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictReconciliationWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictReconciliationWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictReconciliationWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
