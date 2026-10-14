package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling period close snapshot. */
public record RollingPeriodCloseSnapshotValidator(List<RollingPeriodCloseSnapshotRule> rules) {
    public List<String> validate(RollingPeriodCloseSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (RollingPeriodCloseSnapshotRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(RollingPeriodCloseSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingPeriodCloseSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingPeriodCloseSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
