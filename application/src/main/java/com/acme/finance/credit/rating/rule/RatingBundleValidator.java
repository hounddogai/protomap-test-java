package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating bundle. */
public record RatingBundleValidator(List<RatingBundleRule> rules) {
    public List<String> validate(RatingBundle item) {
        List<String> problems = new ArrayList<>();
        for (RatingBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
