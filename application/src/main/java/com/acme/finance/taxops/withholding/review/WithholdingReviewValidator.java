package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding review. */
public record WithholdingReviewValidator(List<WithholdingReviewRule> rules) {
    public List<String> validate(WithholdingReview item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
