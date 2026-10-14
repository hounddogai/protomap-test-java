package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted pool template. */
public record WeightedPoolTemplateValidator(List<WeightedPoolTemplateRule> rules) {
    public List<String> validate(WeightedPoolTemplate item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPoolTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPoolTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPoolTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPoolTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
