package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling distribution variance. */
public record RollingDistributionVarianceValidator(List<RollingDistributionVarianceRule> rules) {
    public List<String> validate(RollingDistributionVariance item) {
        List<String> problems = new ArrayList<>();
        for (RollingDistributionVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingDistributionVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingDistributionVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingDistributionVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
