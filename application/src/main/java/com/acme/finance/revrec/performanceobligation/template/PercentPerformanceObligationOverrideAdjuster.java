package com.acme.finance.revrec.performanceobligation.template;

public record PercentPerformanceObligationOverrideAdjuster(
        double percent) implements PerformanceObligationOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
