package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy allocation snapshot. */
public record LegacyAllocationSnapshotValidator(List<LegacyAllocationSnapshotRule> rules) {
    public List<String> validate(LegacyAllocationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (LegacyAllocationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyAllocationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyAllocationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyAllocationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
