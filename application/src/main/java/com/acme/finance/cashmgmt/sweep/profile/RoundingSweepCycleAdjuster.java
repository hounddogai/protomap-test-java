package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepCycleAdjuster(double step) implements SweepCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
