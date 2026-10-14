package com.acme.finance.revrec.performanceobligation.allocation;

public record PercentRollingPerformanceObligationThresholdAdjuster(
        double percent) implements RollingPerformanceObligationThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingPerformanceObligationThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
