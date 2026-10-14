package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalSweepGroupAdjuster(double step) implements SeasonalSweepGroupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalSweepGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
