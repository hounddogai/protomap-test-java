package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation group. */
public record AllocationGroupValidator(List<AllocationGroupRule> rules) {
    public List<String> validate(AllocationGroup item) {
        List<String> problems = new ArrayList<>();
        for (AllocationGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
