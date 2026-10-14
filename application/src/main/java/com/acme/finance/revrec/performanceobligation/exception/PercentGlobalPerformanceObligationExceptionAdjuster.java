package com.acme.finance.revrec.performanceobligation.exception;

public record PercentGlobalPerformanceObligationExceptionAdjuster(
        double percent) implements GlobalPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalPerformanceObligationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
