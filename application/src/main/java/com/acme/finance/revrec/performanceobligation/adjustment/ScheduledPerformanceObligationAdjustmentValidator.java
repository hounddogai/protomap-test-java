package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled performance obligation adjustment. */
public record ScheduledPerformanceObligationAdjustmentValidator(
        List<ScheduledPerformanceObligationAdjustmentRule> rules) {
    public List<String> validate(ScheduledPerformanceObligationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPerformanceObligationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPerformanceObligationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPerformanceObligationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPerformanceObligationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
