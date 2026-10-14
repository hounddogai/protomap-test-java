package com.acme.finance.revrec.performanceobligation.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation entry. */
public record PerformanceObligationEntryValidator(List<PerformanceObligationEntryRule> rules) {
    public List<String> validate(PerformanceObligationEntry item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PerformanceObligationEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
