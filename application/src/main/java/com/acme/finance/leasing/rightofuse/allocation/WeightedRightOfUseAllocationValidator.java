package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted right of use allocation. */
public record WeightedRightOfUseAllocationValidator(List<WeightedRightOfUseAllocationRule> rules) {
    public List<String> validate(WeightedRightOfUseAllocation item) {
        List<String> problems = new ArrayList<>();
        for (WeightedRightOfUseAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedRightOfUseAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedRightOfUseAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedRightOfUseAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
