package com.acme.finance.revrec.performanceobligation.window;

public record CapPerformanceObligationWindowAdjuster(double cap) implements PerformanceObligationWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationWindow item, double value) {
        return Math.min(value, cap);
    }
}
