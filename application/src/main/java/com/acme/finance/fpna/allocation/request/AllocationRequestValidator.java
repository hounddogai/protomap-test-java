package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation request. */
public record AllocationRequestValidator(List<AllocationRequestRule> rules) {
    public List<String> validate(AllocationRequest item) {
        List<String> problems = new ArrayList<>();
        for (AllocationRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
