package com.acme.finance.revrec.performanceobligation.segment;

public record PerformanceObligationTierTenorDaysOffsetAdjuster(
        double weight) implements PerformanceObligationTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationTier item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
