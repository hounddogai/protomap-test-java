package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public record PercentBatchedPerformanceObligationTargetAdjuster(
        double percent) implements BatchedPerformanceObligationTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPerformanceObligationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
