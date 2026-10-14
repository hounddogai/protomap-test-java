package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default performance obligation mapping. */
public record DefaultPerformanceObligationMappingValidator(List<DefaultPerformanceObligationMappingRule> rules) {
    public List<String> validate(DefaultPerformanceObligationMapping item) {
        List<String> problems = new ArrayList<>();
        for (DefaultPerformanceObligationMappingRule rule : rules) {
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

    public void requireValid(DefaultPerformanceObligationMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultPerformanceObligationMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultPerformanceObligationMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
