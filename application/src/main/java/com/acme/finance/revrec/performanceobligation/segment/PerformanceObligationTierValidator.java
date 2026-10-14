package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation tier. */
public record PerformanceObligationTierValidator(List<PerformanceObligationTierRule> rules) {
    public List<String> validate(PerformanceObligationTier item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PerformanceObligationTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
