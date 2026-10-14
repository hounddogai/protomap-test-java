package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationCheckpointAdjuster(
        double step) implements PerformanceObligationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
