package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating assignment. */
public record RatingAssignmentValidator(List<RatingAssignmentRule> rules) {
    public List<String> validate(RatingAssignment item) {
        List<String> problems = new ArrayList<>();
        for (RatingAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
