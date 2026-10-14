package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped rating plan. */
public record CappedRatingPlanValidator(List<CappedRatingPlanRule> rules) {
    public List<String> validate(CappedRatingPlan item) {
        List<String> problems = new ArrayList<>();
        for (CappedRatingPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedRatingPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedRatingPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedRatingPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
