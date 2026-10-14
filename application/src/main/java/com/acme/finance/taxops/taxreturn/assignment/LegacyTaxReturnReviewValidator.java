package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy tax return review. */
public record LegacyTaxReturnReviewValidator(List<LegacyTaxReturnReviewRule> rules) {
    public List<String> validate(LegacyTaxReturnReview item) {
        List<String> problems = new ArrayList<>();
        for (LegacyTaxReturnReviewRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(LegacyTaxReturnReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyTaxReturnReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyTaxReturnReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
