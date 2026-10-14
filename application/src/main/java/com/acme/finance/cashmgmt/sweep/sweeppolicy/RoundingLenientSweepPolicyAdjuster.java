package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientSweepPolicyAdjuster(double step) implements LenientSweepPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientSweepPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
