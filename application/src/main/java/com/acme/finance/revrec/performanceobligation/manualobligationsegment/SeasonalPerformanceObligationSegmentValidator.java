package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal performance obligation segment. */
public record SeasonalPerformanceObligationSegmentValidator(List<SeasonalPerformanceObligationSegmentRule> rules) {
    public List<String> validate(SeasonalPerformanceObligationSegment item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPerformanceObligationSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPerformanceObligationSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPerformanceObligationSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPerformanceObligationSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
