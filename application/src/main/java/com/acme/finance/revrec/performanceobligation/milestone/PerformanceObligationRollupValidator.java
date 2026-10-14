package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation rollup. */
public record PerformanceObligationRollupValidator(List<PerformanceObligationRollupRule> rules) {
    public List<String> validate(PerformanceObligationRollup item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PerformanceObligationRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
