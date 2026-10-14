package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient performance obligation profile. */
public record LenientPerformanceObligationProfileValidator(List<LenientPerformanceObligationProfileRule> rules) {
    public List<String> validate(LenientPerformanceObligationProfile item) {
        List<String> problems = new ArrayList<>();
        for (LenientPerformanceObligationProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientPerformanceObligationProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientPerformanceObligationProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientPerformanceObligationProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
