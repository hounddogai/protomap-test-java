package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict reconciliation draft. */
public record StrictReconciliationDraftValidator(List<StrictReconciliationDraftRule> rules) {
    public List<String> validate(StrictReconciliationDraft item) {
        List<String> problems = new ArrayList<>();
        for (StrictReconciliationDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictReconciliationDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictReconciliationDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictReconciliationDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
