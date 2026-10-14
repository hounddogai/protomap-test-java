package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record CapCappedPerformanceObligationTierAdjuster(
        double cap) implements CappedPerformanceObligationTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedPerformanceObligationTier item, double value) {
        return Math.min(value, cap);
    }
}
