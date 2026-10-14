package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback reconciliation group. */
public record FallbackReconciliationGroupValidator(List<FallbackReconciliationGroupRule> rules) {
    public List<String> validate(FallbackReconciliationGroup item) {
        List<String> problems = new ArrayList<>();
        for (FallbackReconciliationGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackReconciliationGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackReconciliationGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackReconciliationGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
