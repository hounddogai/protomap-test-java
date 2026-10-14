package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending rating profile. */
public record PendingRatingProfileValidator(List<PendingRatingProfileRule> rules) {
    public List<String> validate(PendingRatingProfile item) {
        List<String> problems = new ArrayList<>();
        for (PendingRatingProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingRatingProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingRatingProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingRatingProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
