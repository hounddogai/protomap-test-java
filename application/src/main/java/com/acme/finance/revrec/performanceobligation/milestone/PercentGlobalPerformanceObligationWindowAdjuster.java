package com.acme.finance.revrec.performanceobligation.milestone;

public record PercentGlobalPerformanceObligationWindowAdjuster(
        double percent) implements GlobalPerformanceObligationWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPerformanceObligationWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
