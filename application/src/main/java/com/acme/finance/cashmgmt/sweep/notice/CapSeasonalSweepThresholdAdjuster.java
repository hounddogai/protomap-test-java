package com.acme.finance.cashmgmt.sweep.notice;

public record CapSeasonalSweepThresholdAdjuster(double cap) implements SeasonalSweepThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalSweepThreshold item, double value) {
        return Math.min(value, cap);
    }
}
