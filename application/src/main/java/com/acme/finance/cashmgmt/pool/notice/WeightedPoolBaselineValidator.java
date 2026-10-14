package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted pool baseline. */
public record WeightedPoolBaselineValidator(List<WeightedPoolBaselineRule> rules) {
    public List<String> validate(WeightedPoolBaseline item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPoolBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPoolBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPoolBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPoolBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
