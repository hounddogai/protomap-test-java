package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepBatchAdjuster(double step) implements SweepBatchStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
