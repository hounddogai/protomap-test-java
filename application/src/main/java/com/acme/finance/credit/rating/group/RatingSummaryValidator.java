package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating summary. */
public record RatingSummaryValidator(List<RatingSummaryRule> rules) {
    public List<String> validate(RatingSummary item) {
        List<String> problems = new ArrayList<>();
        for (RatingSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
