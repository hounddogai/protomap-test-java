package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback performance obligation cycle. */
public record FallbackPerformanceObligationCycleValidator(List<FallbackPerformanceObligationCycleRule> rules) {
    public List<String> validate(FallbackPerformanceObligationCycle item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPerformanceObligationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPerformanceObligationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPerformanceObligationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPerformanceObligationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
