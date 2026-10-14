package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global allocation entry. */
public record GlobalAllocationEntryValidator(List<GlobalAllocationEntryRule> rules) {
    public List<String> validate(GlobalAllocationEntry item) {
        List<String> problems = new ArrayList<>();
        for (GlobalAllocationEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalAllocationEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalAllocationEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalAllocationEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
