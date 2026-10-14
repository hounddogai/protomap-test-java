package com.acme.finance.revrec.performanceobligation.adjustment;

public record CapPerformanceObligationTargetAdjuster(double cap) implements PerformanceObligationTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationTarget item, double value) {
        return Math.min(value, cap);
    }
}
