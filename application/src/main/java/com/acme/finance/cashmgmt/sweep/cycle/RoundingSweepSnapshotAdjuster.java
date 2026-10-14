package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepSnapshotAdjuster(double step) implements SweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
