package com.acme.finance.revrec.performanceobligation.allocation;

public record CapBatchedPerformanceObligationExceptionAdjuster(
        double cap) implements BatchedPerformanceObligationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPerformanceObligationException item, double value) {
        return Math.min(value, cap);
    }
}
