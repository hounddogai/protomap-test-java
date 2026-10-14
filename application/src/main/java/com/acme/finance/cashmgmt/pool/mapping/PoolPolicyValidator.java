package com.acme.finance.cashmgmt.pool.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pool policy. */
public record PoolPolicyValidator(List<PoolPolicyRule> rules) {
    public List<String> validate(PoolPolicy item) {
        List<String> problems = new ArrayList<>();
        for (PoolPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PoolPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PoolPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PoolPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
