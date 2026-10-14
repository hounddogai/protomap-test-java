package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict period close summary. */
public record StrictPeriodCloseSummaryValidator(List<StrictPeriodCloseSummaryRule> rules) {
    public List<String> validate(StrictPeriodCloseSummary item) {
        List<String> problems = new ArrayList<>();
        for (StrictPeriodCloseSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPeriodCloseSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPeriodCloseSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPeriodCloseSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
