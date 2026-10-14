package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepRollupAdjuster(double step) implements SweepRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
