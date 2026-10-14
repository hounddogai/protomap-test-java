package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation mapping. */
public record PerformanceObligationMappingValidator(List<PerformanceObligationMappingRule> rules) {
    public List<String> validate(PerformanceObligationMapping item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PerformanceObligationMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
