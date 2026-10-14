package com.acme.finance.cashmgmt.sweep.cycle;

public record PercentSeasonalSweepGroupAdjuster(double percent) implements SeasonalSweepGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalSweepGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
