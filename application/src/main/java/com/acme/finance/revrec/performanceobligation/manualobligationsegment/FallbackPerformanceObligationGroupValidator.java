package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback performance obligation group. */
public record FallbackPerformanceObligationGroupValidator(List<FallbackPerformanceObligationGroupRule> rules) {
    public List<String> validate(FallbackPerformanceObligationGroup item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPerformanceObligationGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPerformanceObligationGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPerformanceObligationGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPerformanceObligationGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
