package com.acme.finance.closeops.periodclose.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive period close estimate. */
public record AdaptivePeriodCloseEstimateValidator(List<AdaptivePeriodCloseEstimateRule> rules) {
    public List<String> validate(AdaptivePeriodCloseEstimate item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePeriodCloseEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptivePeriodCloseEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePeriodCloseEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePeriodCloseEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
