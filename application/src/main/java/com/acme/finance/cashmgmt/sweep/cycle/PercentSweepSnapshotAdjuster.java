package com.acme.finance.cashmgmt.sweep.cycle;

public record PercentSweepSnapshotAdjuster(double percent) implements SweepSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
