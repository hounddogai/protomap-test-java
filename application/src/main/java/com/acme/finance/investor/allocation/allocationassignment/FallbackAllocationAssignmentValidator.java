package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback allocation assignment. */
public record FallbackAllocationAssignmentValidator(List<FallbackAllocationAssignmentRule> rules) {
    public List<String> validate(FallbackAllocationAssignment item) {
        List<String> problems = new ArrayList<>();
        for (FallbackAllocationAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackAllocationAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackAllocationAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackAllocationAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
