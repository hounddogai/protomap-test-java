package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPerformanceObligationSegmentRequiredRegionRule(
        String message) implements SeasonalPerformanceObligationSegmentRule {
    @Override
    public List<String> check(SeasonalPerformanceObligationSegment item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
