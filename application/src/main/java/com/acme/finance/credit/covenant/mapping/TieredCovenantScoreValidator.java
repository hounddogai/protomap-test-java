package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered covenant score. */
public record TieredCovenantScoreValidator(List<TieredCovenantScoreRule> rules) {
    public List<String> validate(TieredCovenantScore item) {
        List<String> problems = new ArrayList<>();
        for (TieredCovenantScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredCovenantScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredCovenantScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredCovenantScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
