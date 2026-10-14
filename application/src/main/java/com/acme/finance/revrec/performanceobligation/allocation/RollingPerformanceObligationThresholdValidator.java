package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling performance obligation threshold. */
public record RollingPerformanceObligationThresholdValidator(List<RollingPerformanceObligationThresholdRule> rules) {
    public List<String> validate(RollingPerformanceObligationThreshold item) {
        List<String> problems = new ArrayList<>();
        for (RollingPerformanceObligationThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingPerformanceObligationThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingPerformanceObligationThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingPerformanceObligationThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
