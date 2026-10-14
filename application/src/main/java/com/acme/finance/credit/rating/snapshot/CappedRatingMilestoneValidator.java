package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped rating milestone. */
public record CappedRatingMilestoneValidator(List<CappedRatingMilestoneRule> rules) {
    public List<String> validate(CappedRatingMilestone item) {
        List<String> problems = new ArrayList<>();
        for (CappedRatingMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedRatingMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedRatingMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedRatingMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
