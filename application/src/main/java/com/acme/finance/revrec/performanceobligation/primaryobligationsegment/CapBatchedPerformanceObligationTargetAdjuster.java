package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public record CapBatchedPerformanceObligationTargetAdjuster(
        double cap) implements BatchedPerformanceObligationTargetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPerformanceObligationTarget item, double value) {
        return Math.min(value, cap);
    }
}
