package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPerformanceObligationExceptionAdjuster(
        double step) implements BatchedPerformanceObligationExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPerformanceObligationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
