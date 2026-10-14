package com.acme.finance.leasing.remeasurement.checkpoint;

public record CappedRemeasurementCheckpointMinimumOffsetAdjuster(
        double weight) implements CappedRemeasurementCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(CappedRemeasurementCheckpoint item, double value) {
        return value + item.getMinimum() * weight;
    }
}
