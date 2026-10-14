package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted driver tier. */
public record WeightedDriverTierValidator(List<WeightedDriverTierRule> rules) {
    public List<String> validate(WeightedDriverTier item) {
        List<String> problems = new ArrayList<>();
        for (WeightedDriverTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedDriverTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedDriverTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedDriverTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
