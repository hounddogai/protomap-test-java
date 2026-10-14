package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record PercentFallbackPerformanceObligationGroupAdjuster(
        double percent) implements FallbackPerformanceObligationGroupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPerformanceObligationGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
