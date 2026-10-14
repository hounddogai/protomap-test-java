package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record TieredPerformanceObligationSegmentRequiredSegmentRule(
        String message) implements TieredPerformanceObligationSegmentRule {
    @Override
    public List<String> check(TieredPerformanceObligationSegment item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
