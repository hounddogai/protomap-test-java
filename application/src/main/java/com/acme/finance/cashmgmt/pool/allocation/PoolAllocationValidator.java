package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool allocation. */
public record PoolAllocationValidator(List<PoolAllocationRule> rules) {
    public List<String> validate(PoolAllocation item) {
        List<String> problems = new ArrayList<>();
        for (PoolAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
