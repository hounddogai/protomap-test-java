package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global allocation checkpoint. */
public record GlobalAllocationCheckpointValidator(List<GlobalAllocationCheckpointRule> rules) {
    public List<String> validate(GlobalAllocationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (GlobalAllocationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalAllocationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalAllocationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalAllocationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
