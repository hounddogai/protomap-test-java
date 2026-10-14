package com.acme.finance.cashmgmt.sweep.notice;

public record MinimumSeasonalSweepThresholdAdjuster(double minimum) implements SeasonalSweepThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalSweepThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
