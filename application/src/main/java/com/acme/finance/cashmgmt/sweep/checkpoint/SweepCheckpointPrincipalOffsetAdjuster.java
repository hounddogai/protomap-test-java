package com.acme.finance.cashmgmt.sweep.checkpoint;

public record SweepCheckpointPrincipalOffsetAdjuster(double weight) implements SweepCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(SweepCheckpoint item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
