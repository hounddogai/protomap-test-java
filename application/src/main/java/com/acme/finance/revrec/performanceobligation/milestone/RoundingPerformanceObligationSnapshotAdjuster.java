package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationSnapshotAdjuster(
        double step) implements PerformanceObligationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
