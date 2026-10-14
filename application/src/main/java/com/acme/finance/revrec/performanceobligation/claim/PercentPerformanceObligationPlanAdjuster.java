package com.acme.finance.revrec.performanceobligation.claim;

public record PercentPerformanceObligationPlanAdjuster(double percent) implements PerformanceObligationPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
