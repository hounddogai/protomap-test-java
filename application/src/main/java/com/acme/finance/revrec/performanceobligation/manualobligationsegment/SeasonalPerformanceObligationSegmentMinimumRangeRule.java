package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPerformanceObligationSegmentMinimumRangeRule(
        double min,
        double max) implements SeasonalPerformanceObligationSegmentRule {
    @Override
    public List<String> check(SeasonalPerformanceObligationSegment item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
