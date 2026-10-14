package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary allocation adjustment. */
public record PrimaryAllocationAdjustmentValidator(List<PrimaryAllocationAdjustmentRule> rules) {
    public List<String> validate(PrimaryAllocationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryAllocationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryAllocationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryAllocationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryAllocationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
