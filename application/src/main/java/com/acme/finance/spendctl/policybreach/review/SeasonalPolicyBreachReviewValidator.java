package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal policy breach review. */
public record SeasonalPolicyBreachReviewValidator(List<SeasonalPolicyBreachReviewRule> rules) {
    public List<String> validate(SeasonalPolicyBreachReview item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPolicyBreachReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPolicyBreachReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPolicyBreachReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPolicyBreachReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
