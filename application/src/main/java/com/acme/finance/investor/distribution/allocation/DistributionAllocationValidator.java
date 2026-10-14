package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution allocation. */
public record DistributionAllocationValidator(List<DistributionAllocationRule> rules) {
    public List<String> validate(DistributionAllocation item) {
        List<String> problems = new ArrayList<>();
        for (DistributionAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
