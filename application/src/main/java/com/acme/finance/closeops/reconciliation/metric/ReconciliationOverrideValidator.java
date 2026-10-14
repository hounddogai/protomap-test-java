package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation override. */
public record ReconciliationOverrideValidator(List<ReconciliationOverrideRule> rules) {
    public List<String> validate(ReconciliationOverride item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
