package com.acme.finance.revrec.performanceobligation.entry;

public record PerformanceObligationGroupQuantityOffsetAdjuster(
        double weight) implements PerformanceObligationGroupStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationGroup item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
