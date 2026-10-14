package com.acme.finance.revrec.performanceobligation.window;

public record PercentPerformanceObligationProfileAdjuster(
        double percent) implements PerformanceObligationProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
