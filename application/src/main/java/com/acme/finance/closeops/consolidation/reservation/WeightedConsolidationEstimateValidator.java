package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted consolidation estimate. */
public record WeightedConsolidationEstimateValidator(List<WeightedConsolidationEstimateRule> rules) {
    public List<String> validate(WeightedConsolidationEstimate item) {
        List<String> problems = new ArrayList<>();
        for (WeightedConsolidationEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedConsolidationEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedConsolidationEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedConsolidationEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
