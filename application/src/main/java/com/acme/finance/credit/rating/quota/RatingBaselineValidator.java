package com.acme.finance.credit.rating.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating baseline. */
public record RatingBaselineValidator(List<RatingBaselineRule> rules) {
    public List<String> validate(RatingBaseline item) {
        List<String> problems = new ArrayList<>();
        for (RatingBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
