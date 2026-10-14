package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationSegmentRequiredFiscalPeriodRule(
        String message) implements PerformanceObligationSegmentRule {
    @Override
    public List<String> check(PerformanceObligationSegment item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
