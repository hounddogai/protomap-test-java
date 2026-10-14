package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record CapFallbackPerformanceObligationGroupAdjuster(
        double cap) implements FallbackPerformanceObligationGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPerformanceObligationGroup item, double value) {
        return Math.min(value, cap);
    }
}
