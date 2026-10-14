package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback reconciliation adjustment. */
public record FallbackReconciliationAdjustmentValidator(List<FallbackReconciliationAdjustmentRule> rules) {
    public List<String> validate(FallbackReconciliationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (FallbackReconciliationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackReconciliationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackReconciliationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackReconciliationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
