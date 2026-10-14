package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record PercentLenientPerformanceObligationProfileAdjuster(
        double percent) implements LenientPerformanceObligationProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientPerformanceObligationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
