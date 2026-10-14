package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalSweepSnapshotAdjuster(double step) implements GlobalSweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalSweepSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
