package com.acme.finance.revrec.performanceobligation.window;

public record CapPerformanceObligationThresholdAdjuster(double cap) implements PerformanceObligationThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationThreshold item, double value) {
        return Math.min(value, cap);
    }
}
