package com.acme.finance.revrec.performanceobligation.window;

public record CapPerformanceObligationProfileAdjuster(double cap) implements PerformanceObligationProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationProfile item, double value) {
        return Math.min(value, cap);
    }
}
