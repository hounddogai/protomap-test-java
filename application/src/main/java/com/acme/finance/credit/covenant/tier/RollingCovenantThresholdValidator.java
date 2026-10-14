package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling covenant threshold. */
public record RollingCovenantThresholdValidator(List<RollingCovenantThresholdRule> rules) {
    public List<String> validate(RollingCovenantThreshold item) {
        List<String> problems = new ArrayList<>();
        for (RollingCovenantThresholdRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(RollingCovenantThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingCovenantThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingCovenantThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
