package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy distribution estimate. */
public record LegacyDistributionEstimateValidator(List<LegacyDistributionEstimateRule> rules) {
    public List<String> validate(LegacyDistributionEstimate item) {
        List<String> problems = new ArrayList<>();
        for (LegacyDistributionEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyDistributionEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyDistributionEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyDistributionEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
