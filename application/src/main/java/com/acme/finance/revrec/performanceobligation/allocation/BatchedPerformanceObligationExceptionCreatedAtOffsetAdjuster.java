package com.acme.finance.revrec.performanceobligation.allocation;

public record BatchedPerformanceObligationExceptionCreatedAtOffsetAdjuster(
        double weight) implements BatchedPerformanceObligationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(BatchedPerformanceObligationException item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
