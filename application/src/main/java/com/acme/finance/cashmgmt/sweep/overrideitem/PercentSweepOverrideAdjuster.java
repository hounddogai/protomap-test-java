package com.acme.finance.cashmgmt.sweep.overrideitem;

public record PercentSweepOverrideAdjuster(double percent) implements SweepOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
