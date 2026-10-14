package com.acme.finance.fpna.planversion.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted plan version tier. */
public record WeightedPlanVersionTierValidator(List<WeightedPlanVersionTierRule> rules) {
    public List<String> validate(WeightedPlanVersionTier item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPlanVersionTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPlanVersionTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPlanVersionTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPlanVersionTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
