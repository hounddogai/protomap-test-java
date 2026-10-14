package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPerformanceObligationSegmentRegionLengthRule(
        int maxLength) implements SeasonalPerformanceObligationSegmentRule {
    @Override
    public List<String> check(SeasonalPerformanceObligationSegment item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
