package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a policy breach review. */
public record PolicyBreachReviewValidator(List<PolicyBreachReviewRule> rules) {
    public List<String> validate(PolicyBreachReview item) {
        List<String> problems = new ArrayList<>();
        for (PolicyBreachReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PolicyBreachReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PolicyBreachReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PolicyBreachReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
