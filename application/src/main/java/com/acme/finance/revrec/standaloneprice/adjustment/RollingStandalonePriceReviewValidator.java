package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling standalone price review. */
public record RollingStandalonePriceReviewValidator(List<RollingStandalonePriceReviewRule> rules) {
    public List<String> validate(RollingStandalonePriceReview item) {
        List<String> problems = new ArrayList<>();
        for (RollingStandalonePriceReviewRule rule : rules) {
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

    public void requireValid(RollingStandalonePriceReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingStandalonePriceReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingStandalonePriceReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
