package com.acme.finance.revrec.performanceobligation.mapping;

public record PercentStrictPerformanceObligationPlanAdjuster(
        double percent) implements StrictPerformanceObligationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictPerformanceObligationPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
