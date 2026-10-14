package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation snapshot. */
public record AllocationSnapshotValidator(List<AllocationSnapshotRule> rules) {
    public List<String> validate(AllocationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (AllocationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
