package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default performance obligation exception. */
public record DefaultPerformanceObligationExceptionValidator(List<DefaultPerformanceObligationExceptionRule> rules) {
    public List<String> validate(DefaultPerformanceObligationException item) {
        List<String> problems = new ArrayList<>();
        for (DefaultPerformanceObligationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultPerformanceObligationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultPerformanceObligationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultPerformanceObligationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
