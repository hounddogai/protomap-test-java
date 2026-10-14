package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict period close batch. */
public record StrictPeriodCloseBatchValidator(List<StrictPeriodCloseBatchRule> rules) {
    public List<String> validate(StrictPeriodCloseBatch item) {
        List<String> problems = new ArrayList<>();
        for (StrictPeriodCloseBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictPeriodCloseBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPeriodCloseBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPeriodCloseBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
