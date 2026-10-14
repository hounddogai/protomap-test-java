package com.acme.finance.revrec.performanceobligation.adjustment;

public record PerformanceObligationTargetLimitOffsetAdjuster(
        double weight) implements PerformanceObligationTargetModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationTarget item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
