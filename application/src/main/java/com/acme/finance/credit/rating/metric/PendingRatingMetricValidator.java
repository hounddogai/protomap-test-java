package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending rating metric. */
public record PendingRatingMetricValidator(List<PendingRatingMetricRule> rules) {
    public List<String> validate(PendingRatingMetric item) {
        List<String> problems = new ArrayList<>();
        for (PendingRatingMetricRule rule : rules) {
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

    public void requireValid(PendingRatingMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingRatingMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingRatingMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
