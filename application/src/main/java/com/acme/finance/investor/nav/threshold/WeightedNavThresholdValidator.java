package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted nav threshold. */
public record WeightedNavThresholdValidator(List<WeightedNavThresholdRule> rules) {
    public List<String> validate(WeightedNavThreshold item) {
        List<String> problems = new ArrayList<>();
        for (WeightedNavThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedNavThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedNavThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedNavThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
