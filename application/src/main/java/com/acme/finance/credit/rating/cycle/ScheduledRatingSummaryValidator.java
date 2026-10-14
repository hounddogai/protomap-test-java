package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled rating summary. */
public record ScheduledRatingSummaryValidator(List<ScheduledRatingSummaryRule> rules) {
    public List<String> validate(ScheduledRatingSummary item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledRatingSummaryRule rule : rules) {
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

    public void requireValid(ScheduledRatingSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledRatingSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledRatingSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
