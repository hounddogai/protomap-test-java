package com.acme.finance.cashmgmt.sweep.profile;

public record PercentSweepProfileAdjuster(double percent) implements SweepProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
