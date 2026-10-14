package com.acme.finance.revrec.performanceobligation.adjustment;

public record PercentPerformanceObligationTargetAdjuster(
        double percent) implements PerformanceObligationTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
