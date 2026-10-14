package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary standalone price review. */
public record PrimaryStandalonePriceReviewValidator(List<PrimaryStandalonePriceReviewRule> rules) {
    public List<String> validate(PrimaryStandalonePriceReview item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryStandalonePriceReviewRule rule : rules) {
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

    public void requireValid(PrimaryStandalonePriceReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryStandalonePriceReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryStandalonePriceReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
