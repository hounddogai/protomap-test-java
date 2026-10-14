package com.acme.finance.revrec.performanceobligation.mapping;

public record StrictPerformanceObligationPlanFxRateOffsetAdjuster(
        double weight) implements StrictPerformanceObligationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(StrictPerformanceObligationPlan item, double value) {
        return value + item.getFxRate() * weight;
    }
}
