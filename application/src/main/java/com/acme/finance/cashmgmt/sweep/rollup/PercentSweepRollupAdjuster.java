package com.acme.finance.cashmgmt.sweep.rollup;

public record PercentSweepRollupAdjuster(double percent) implements SweepRollupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
