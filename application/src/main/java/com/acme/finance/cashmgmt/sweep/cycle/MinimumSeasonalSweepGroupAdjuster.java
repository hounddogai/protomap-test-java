package com.acme.finance.cashmgmt.sweep.cycle;

public record MinimumSeasonalSweepGroupAdjuster(double minimum) implements SeasonalSweepGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalSweepGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
