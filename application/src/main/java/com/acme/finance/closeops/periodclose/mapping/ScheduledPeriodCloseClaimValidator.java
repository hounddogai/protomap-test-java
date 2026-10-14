package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled period close claim. */
public record ScheduledPeriodCloseClaimValidator(List<ScheduledPeriodCloseClaimRule> rules) {
    public List<String> validate(ScheduledPeriodCloseClaim item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPeriodCloseClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPeriodCloseClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPeriodCloseClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPeriodCloseClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
