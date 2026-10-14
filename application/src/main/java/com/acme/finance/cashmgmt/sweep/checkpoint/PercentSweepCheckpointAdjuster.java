package com.acme.finance.cashmgmt.sweep.checkpoint;

public record PercentSweepCheckpointAdjuster(double percent) implements SweepCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
