package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimarySweepTierAdjuster(double step) implements PrimarySweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimarySweepTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
