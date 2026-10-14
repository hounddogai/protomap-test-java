package com.acme.finance.revrec.performanceobligation.mapping;

public record CapStrictPerformanceObligationPlanAdjuster(
        double cap) implements StrictPerformanceObligationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPerformanceObligationPlan item, double value) {
        return Math.min(value, cap);
    }
}
