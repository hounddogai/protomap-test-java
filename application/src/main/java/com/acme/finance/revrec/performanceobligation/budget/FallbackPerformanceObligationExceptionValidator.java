package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback performance obligation exception. */
public record FallbackPerformanceObligationExceptionValidator(List<FallbackPerformanceObligationExceptionRule> rules) {
    public List<String> validate(FallbackPerformanceObligationException item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPerformanceObligationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPerformanceObligationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPerformanceObligationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPerformanceObligationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
