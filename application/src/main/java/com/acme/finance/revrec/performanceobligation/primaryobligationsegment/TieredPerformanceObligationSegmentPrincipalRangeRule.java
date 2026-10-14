package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationSegmentPrincipalRangeRule(
        double min,
        double max) implements TieredPerformanceObligationSegmentRule {
    @Override
    public List<String> check(TieredPerformanceObligationSegment item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
