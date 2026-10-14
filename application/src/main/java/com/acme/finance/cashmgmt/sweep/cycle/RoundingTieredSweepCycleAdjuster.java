package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredSweepCycleAdjuster(double step) implements TieredSweepCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredSweepCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
