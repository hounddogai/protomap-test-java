package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched allocation entry. */
public record BatchedAllocationEntryValidator(List<BatchedAllocationEntryRule> rules) {
    public List<String> validate(BatchedAllocationEntry item) {
        List<String> problems = new ArrayList<>();
        for (BatchedAllocationEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedAllocationEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedAllocationEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedAllocationEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
