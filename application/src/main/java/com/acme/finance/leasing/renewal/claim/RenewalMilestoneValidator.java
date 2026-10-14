package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal milestone. */
public record RenewalMilestoneValidator(List<RenewalMilestoneRule> rules) {
    public List<String> validate(RenewalMilestone item) {
        List<String> problems = new ArrayList<>();
        for (RenewalMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
