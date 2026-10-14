package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation baseline. */
public record ReconciliationBaselineValidator(List<ReconciliationBaselineRule> rules) {
    public List<String> validate(ReconciliationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
