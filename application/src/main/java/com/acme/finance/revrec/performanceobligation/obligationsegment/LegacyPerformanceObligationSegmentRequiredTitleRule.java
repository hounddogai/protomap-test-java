package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPerformanceObligationSegmentRequiredTitleRule(
        String message) implements LegacyPerformanceObligationSegmentRule {
    @Override
    public List<String> check(LegacyPerformanceObligationSegment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
