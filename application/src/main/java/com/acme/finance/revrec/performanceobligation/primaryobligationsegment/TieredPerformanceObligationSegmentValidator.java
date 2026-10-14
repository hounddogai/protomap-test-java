package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered performance obligation segment. */
public record TieredPerformanceObligationSegmentValidator(List<TieredPerformanceObligationSegmentRule> rules) {
    public List<String> validate(TieredPerformanceObligationSegment item) {
        List<String> problems = new ArrayList<>();
        for (TieredPerformanceObligationSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPerformanceObligationSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPerformanceObligationSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPerformanceObligationSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
