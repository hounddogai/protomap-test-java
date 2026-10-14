package com.acme.finance.revrec.performanceobligation.allocation;

public record PercentBatchedPerformanceObligationExceptionAdjuster(
        double percent) implements BatchedPerformanceObligationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPerformanceObligationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
