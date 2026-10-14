package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual review. */
public record AccrualReviewValidator(List<AccrualReviewRule> rules) {
    public List<String> validate(AccrualReview item) {
        List<String> problems = new ArrayList<>();
        for (AccrualReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AccrualReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
