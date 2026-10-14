package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool group. */
public record PoolGroupValidator(List<PoolGroupRule> rules) {
    public List<String> validate(PoolGroup item) {
        List<String> problems = new ArrayList<>();
        for (PoolGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
