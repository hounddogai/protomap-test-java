package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version review. */
public record PlanVersionReviewValidator(List<PlanVersionReviewRule> rules) {
    public List<String> validate(PlanVersionReview item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
