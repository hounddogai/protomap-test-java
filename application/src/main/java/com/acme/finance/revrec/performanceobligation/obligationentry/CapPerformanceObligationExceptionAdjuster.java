package com.acme.finance.revrec.performanceobligation.obligationentry;

public record CapPerformanceObligationExceptionAdjuster(double cap) implements PerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationException item, double value) {
        return Math.min(value, cap);
    }
}
