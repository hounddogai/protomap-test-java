package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep review. */
public record SweepReviewValidator(List<SweepReviewRule> rules) {
    public List<String> validate(SweepReview item) {
        List<String> problems = new ArrayList<>();
        for (SweepReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
