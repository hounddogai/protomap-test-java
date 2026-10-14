package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback performance obligation claim. */
public record FallbackPerformanceObligationClaimValidator(List<FallbackPerformanceObligationClaimRule> rules) {
    public List<String> validate(FallbackPerformanceObligationClaim item) {
        List<String> problems = new ArrayList<>();
        for (FallbackPerformanceObligationClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackPerformanceObligationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackPerformanceObligationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackPerformanceObligationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
