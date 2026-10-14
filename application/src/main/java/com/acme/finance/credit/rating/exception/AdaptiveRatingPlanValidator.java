package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive rating plan. */
public record AdaptiveRatingPlanValidator(List<AdaptiveRatingPlanRule> rules) {
    public List<String> validate(AdaptiveRatingPlan item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveRatingPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveRatingPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveRatingPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveRatingPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
