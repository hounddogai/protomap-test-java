package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive performance obligation policy. */
public record AdaptivePerformanceObligationPolicyValidator(List<AdaptivePerformanceObligationPolicyRule> rules) {
    public List<String> validate(AdaptivePerformanceObligationPolicy item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePerformanceObligationPolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptivePerformanceObligationPolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePerformanceObligationPolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePerformanceObligationPolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
