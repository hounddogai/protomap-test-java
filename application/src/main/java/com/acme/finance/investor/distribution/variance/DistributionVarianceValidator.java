package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution variance. */
public record DistributionVarianceValidator(List<DistributionVarianceRule> rules) {
    public List<String> validate(DistributionVariance item) {
        List<String> problems = new ArrayList<>();
        for (DistributionVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
