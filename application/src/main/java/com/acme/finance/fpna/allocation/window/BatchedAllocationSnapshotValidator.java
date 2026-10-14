package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched allocation snapshot. */
public record BatchedAllocationSnapshotValidator(List<BatchedAllocationSnapshotRule> rules) {
    public List<String> validate(BatchedAllocationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (BatchedAllocationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedAllocationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedAllocationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedAllocationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
