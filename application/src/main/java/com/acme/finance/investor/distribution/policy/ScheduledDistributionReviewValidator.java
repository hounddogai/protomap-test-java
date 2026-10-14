package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled distribution review. */
public record ScheduledDistributionReviewValidator(List<ScheduledDistributionReviewRule> rules) {
    public List<String> validate(ScheduledDistributionReview item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledDistributionReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledDistributionReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledDistributionReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledDistributionReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
