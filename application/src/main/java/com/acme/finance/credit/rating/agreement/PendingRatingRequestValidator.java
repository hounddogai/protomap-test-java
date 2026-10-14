package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending rating request. */
public record PendingRatingRequestValidator(List<PendingRatingRequestRule> rules) {
    public List<String> validate(PendingRatingRequest item) {
        List<String> problems = new ArrayList<>();
        for (PendingRatingRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingRatingRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingRatingRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingRatingRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
