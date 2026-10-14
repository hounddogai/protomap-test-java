package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched consolidation snapshot. */
public record BatchedConsolidationSnapshotValidator(List<BatchedConsolidationSnapshotRule> rules) {
    public List<String> validate(BatchedConsolidationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (BatchedConsolidationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedConsolidationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedConsolidationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedConsolidationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
