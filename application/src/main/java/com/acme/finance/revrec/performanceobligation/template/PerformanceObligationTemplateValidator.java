package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation template. */
public record PerformanceObligationTemplateValidator(List<PerformanceObligationTemplateRule> rules) {
    public List<String> validate(PerformanceObligationTemplate item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationTemplateRule rule : rules) {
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

    public void requireValid(PerformanceObligationTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
