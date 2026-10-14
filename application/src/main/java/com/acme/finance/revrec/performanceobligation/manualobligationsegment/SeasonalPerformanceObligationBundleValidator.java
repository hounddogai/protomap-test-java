package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal performance obligation bundle. */
public record SeasonalPerformanceObligationBundleValidator(List<SeasonalPerformanceObligationBundleRule> rules) {
    public List<String> validate(SeasonalPerformanceObligationBundle item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPerformanceObligationBundleRule rule : rules) {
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

    public void requireValid(SeasonalPerformanceObligationBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPerformanceObligationBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPerformanceObligationBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
