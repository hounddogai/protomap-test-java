package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalSweepThresholdAdjuster(double step) implements SeasonalSweepThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalSweepThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
