package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary distribution target. */
public record PrimaryDistributionTargetValidator(List<PrimaryDistributionTargetRule> rules) {
    public List<String> validate(PrimaryDistributionTarget item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryDistributionTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryDistributionTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryDistributionTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryDistributionTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
