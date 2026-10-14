package com.acme.finance.investor.distribution.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual distribution allocation. */
public record ManualDistributionAllocationValidator(List<ManualDistributionAllocationRule> rules) {
    public List<String> validate(ManualDistributionAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ManualDistributionAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualDistributionAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualDistributionAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualDistributionAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
