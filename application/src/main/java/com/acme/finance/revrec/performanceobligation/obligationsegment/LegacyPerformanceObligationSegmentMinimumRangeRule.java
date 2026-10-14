package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPerformanceObligationSegmentMinimumRangeRule(
        double min,
        double max) implements LegacyPerformanceObligationSegmentRule {
    @Override
    public List<String> check(LegacyPerformanceObligationSegment item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
