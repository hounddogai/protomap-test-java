package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched rating adjustment. */
public record BatchedRatingAdjustmentValidator(List<BatchedRatingAdjustmentRule> rules) {
    public List<String> validate(BatchedRatingAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (BatchedRatingAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedRatingAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedRatingAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedRatingAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
