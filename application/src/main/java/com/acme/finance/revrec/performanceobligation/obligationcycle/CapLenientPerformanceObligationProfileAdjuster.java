package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record CapLenientPerformanceObligationProfileAdjuster(
        double cap) implements LenientPerformanceObligationProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientPerformanceObligationProfile item, double value) {
        return Math.min(value, cap);
    }
}
