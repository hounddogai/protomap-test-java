package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution segment. */
public record DistributionSegmentValidator(List<DistributionSegmentRule> rules) {
    public List<String> validate(DistributionSegment item) {
        List<String> problems = new ArrayList<>();
        for (DistributionSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
