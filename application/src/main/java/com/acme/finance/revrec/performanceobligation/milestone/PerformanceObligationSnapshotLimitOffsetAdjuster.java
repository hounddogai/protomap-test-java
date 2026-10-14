package com.acme.finance.revrec.performanceobligation.milestone;

public record PerformanceObligationSnapshotLimitOffsetAdjuster(
        double weight) implements PerformanceObligationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationSnapshot item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
