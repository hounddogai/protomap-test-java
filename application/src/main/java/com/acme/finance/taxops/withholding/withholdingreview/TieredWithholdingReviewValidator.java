package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered withholding review. */
public record TieredWithholdingReviewValidator(List<TieredWithholdingReviewRule> rules) {
    public List<String> validate(TieredWithholdingReview item) {
        List<String> problems = new ArrayList<>();
        for (TieredWithholdingReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredWithholdingReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredWithholdingReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredWithholdingReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
