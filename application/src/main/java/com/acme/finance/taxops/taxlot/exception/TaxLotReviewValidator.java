package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot review. */
public record TaxLotReviewValidator(List<TaxLotReviewRule> rules) {
    public List<String> validate(TaxLotReview item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotReviewRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotReview item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotReview> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotReview item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
