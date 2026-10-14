package com.acme.finance.investor.distribution.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution threshold. */
public record DistributionThresholdValidator(List<DistributionThresholdRule> rules) {
    public List<String> validate(DistributionThreshold item) {
        List<String> problems = new ArrayList<>();
        for (DistributionThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
