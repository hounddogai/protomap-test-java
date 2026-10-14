package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation review. */
public record PerformanceObligationReviewValidator(List<PerformanceObligationReviewRule> rules) {
    public List<String> validate(PerformanceObligationReview item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PerformanceObligationReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
