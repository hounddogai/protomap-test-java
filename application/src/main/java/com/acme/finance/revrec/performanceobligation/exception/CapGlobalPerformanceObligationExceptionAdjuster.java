package com.acme.finance.revrec.performanceobligation.exception;

public record CapGlobalPerformanceObligationExceptionAdjuster(
        double cap) implements GlobalPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalPerformanceObligationException item, double value) {
        return Math.min(value, cap);
    }
}
