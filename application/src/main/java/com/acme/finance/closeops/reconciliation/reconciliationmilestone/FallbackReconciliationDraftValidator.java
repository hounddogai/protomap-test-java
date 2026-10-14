package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback reconciliation draft. */
public record FallbackReconciliationDraftValidator(List<FallbackReconciliationDraftRule> rules) {
    public List<String> validate(FallbackReconciliationDraft item) {
        List<String> problems = new ArrayList<>();
        for (FallbackReconciliationDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackReconciliationDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackReconciliationDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackReconciliationDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
