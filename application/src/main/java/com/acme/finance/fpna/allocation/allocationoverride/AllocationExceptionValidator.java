package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation exception. */
public record AllocationExceptionValidator(List<AllocationExceptionRule> rules) {
    public List<String> validate(AllocationException item) {
        List<String> problems = new ArrayList<>();
        for (AllocationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
