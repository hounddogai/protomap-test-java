package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a distribution milestone. */
public record DistributionMilestoneValidator(List<DistributionMilestoneRule> rules) {
    public List<String> validate(DistributionMilestone item) {
        List<String> problems = new ArrayList<>();
        for (DistributionMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DistributionMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DistributionMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DistributionMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
