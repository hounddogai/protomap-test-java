package com.acme.finance.revrec.performanceobligation.template;

public record CapPerformanceObligationOverrideAdjuster(double cap) implements PerformanceObligationOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationOverride item, double value) {
        return Math.min(value, cap);
    }
}
