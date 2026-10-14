package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict allocation cycle. */
public record StrictAllocationCycleValidator(List<StrictAllocationCycleRule> rules) {
    public List<String> validate(StrictAllocationCycle item) {
        List<String> problems = new ArrayList<>();
        for (StrictAllocationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictAllocationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictAllocationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictAllocationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
