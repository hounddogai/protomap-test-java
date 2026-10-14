package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict performance obligation plan. */
public record StrictPerformanceObligationPlanValidator(List<StrictPerformanceObligationPlanRule> rules) {
    public List<String> validate(StrictPerformanceObligationPlan item) {
        List<String> problems = new ArrayList<>();
        for (StrictPerformanceObligationPlanRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(StrictPerformanceObligationPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictPerformanceObligationPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictPerformanceObligationPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
