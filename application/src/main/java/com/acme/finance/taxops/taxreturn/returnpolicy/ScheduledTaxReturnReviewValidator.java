package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled tax return review. */
public record ScheduledTaxReturnReviewValidator(List<ScheduledTaxReturnReviewRule> rules) {
    public List<String> validate(ScheduledTaxReturnReview item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledTaxReturnReviewRule rule : rules) {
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

    public void requireValid(ScheduledTaxReturnReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledTaxReturnReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledTaxReturnReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
