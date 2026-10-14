package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation assignment. */
public record ReconciliationAssignmentValidator(List<ReconciliationAssignmentRule> rules) {
    public List<String> validate(ReconciliationAssignment item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
