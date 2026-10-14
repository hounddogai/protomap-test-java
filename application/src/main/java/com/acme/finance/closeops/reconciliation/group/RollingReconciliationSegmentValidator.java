package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling reconciliation segment. */
public record RollingReconciliationSegmentValidator(List<RollingReconciliationSegmentRule> rules) {
    public List<String> validate(RollingReconciliationSegment item) {
        List<String> problems = new ArrayList<>();
        for (RollingReconciliationSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingReconciliationSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingReconciliationSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingReconciliationSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
