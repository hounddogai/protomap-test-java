package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool entry. */
public record PoolEntryValidator(List<PoolEntryRule> rules) {
    public List<String> validate(PoolEntry item) {
        List<String> problems = new ArrayList<>();
        for (PoolEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
