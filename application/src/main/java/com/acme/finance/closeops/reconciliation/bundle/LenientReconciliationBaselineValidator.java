package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient reconciliation baseline. */
public record LenientReconciliationBaselineValidator(List<LenientReconciliationBaselineRule> rules) {
    public List<String> validate(LenientReconciliationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (LenientReconciliationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientReconciliationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientReconciliationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientReconciliationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
