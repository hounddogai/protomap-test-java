package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted allocation entry. */
public record WeightedAllocationEntryValidator(List<WeightedAllocationEntryRule> rules) {
    public List<String> validate(WeightedAllocationEntry item) {
        List<String> problems = new ArrayList<>();
        for (WeightedAllocationEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedAllocationEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedAllocationEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedAllocationEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
