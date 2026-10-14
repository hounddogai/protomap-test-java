package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepOverrideAdjuster(double step) implements SweepOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
