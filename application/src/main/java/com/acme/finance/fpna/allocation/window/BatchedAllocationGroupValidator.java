package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched allocation group. */
public record BatchedAllocationGroupValidator(List<BatchedAllocationGroupRule> rules) {
    public List<String> validate(BatchedAllocationGroup item) {
        List<String> problems = new ArrayList<>();
        for (BatchedAllocationGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedAllocationGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedAllocationGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedAllocationGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
