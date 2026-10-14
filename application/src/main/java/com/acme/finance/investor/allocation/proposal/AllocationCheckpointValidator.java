package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation checkpoint. */
public record AllocationCheckpointValidator(List<AllocationCheckpointRule> rules) {
    public List<String> validate(AllocationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (AllocationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
