package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling distribution threshold. */
public record RollingDistributionThresholdValidator(List<RollingDistributionThresholdRule> rules) {
    public List<String> validate(RollingDistributionThreshold item) {
        List<String> problems = new ArrayList<>();
        for (RollingDistributionThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingDistributionThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingDistributionThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingDistributionThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
