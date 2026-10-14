package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict distribution assignment. */
public record StrictDistributionAssignmentValidator(List<StrictDistributionAssignmentRule> rules) {
    public List<String> validate(StrictDistributionAssignment item) {
        List<String> problems = new ArrayList<>();
        for (StrictDistributionAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictDistributionAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictDistributionAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictDistributionAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
