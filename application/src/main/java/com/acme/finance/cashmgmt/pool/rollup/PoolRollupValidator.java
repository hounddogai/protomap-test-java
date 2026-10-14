package com.acme.finance.cashmgmt.pool.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool rollup. */
public record PoolRollupValidator(List<PoolRollupRule> rules) {
    public List<String> validate(PoolRollup item) {
        List<String> problems = new ArrayList<>();
        for (PoolRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
