package com.acme.finance.cashmgmt.pool.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global pool tier. */
public record GlobalPoolTierValidator(List<GlobalPoolTierRule> rules) {
    public List<String> validate(GlobalPoolTier item) {
        List<String> problems = new ArrayList<>();
        for (GlobalPoolTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalPoolTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalPoolTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalPoolTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
