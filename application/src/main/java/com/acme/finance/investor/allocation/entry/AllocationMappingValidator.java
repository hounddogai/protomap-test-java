package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation mapping. */
public record AllocationMappingValidator(List<AllocationMappingRule> rules) {
    public List<String> validate(AllocationMapping item) {
        List<String> problems = new ArrayList<>();
        for (AllocationMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
