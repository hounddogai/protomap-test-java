package com.acme.finance.credit.limitbreach.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled limit breach segment. */
public record ScheduledLimitBreachSegmentValidator(List<ScheduledLimitBreachSegmentRule> rules) {
    public List<String> validate(ScheduledLimitBreachSegment item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledLimitBreachSegmentRule rule : rules) {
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

    public void requireValid(ScheduledLimitBreachSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledLimitBreachSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledLimitBreachSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
