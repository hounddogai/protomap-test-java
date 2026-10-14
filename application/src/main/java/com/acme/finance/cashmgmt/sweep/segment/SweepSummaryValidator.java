package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep summary. */
public record SweepSummaryValidator(List<SweepSummaryRule> rules) {
    public List<String> validate(SweepSummary item) {
        List<String> problems = new ArrayList<>();
        for (SweepSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
