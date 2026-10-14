package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted period close allocation. */
public record WeightedPeriodCloseAllocationValidator(List<WeightedPeriodCloseAllocationRule> rules) {
    public List<String> validate(WeightedPeriodCloseAllocation item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPeriodCloseAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPeriodCloseAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPeriodCloseAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPeriodCloseAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
