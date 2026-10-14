package com.acme.finance.revrec.performanceobligation.segment;

public record CapPerformanceObligationTierAdjuster(double cap) implements PerformanceObligationTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationTier item, double value) {
        return Math.min(value, cap);
    }
}
