package com.acme.finance.closeops.elimination.entry;

public record CappedEliminationCheckpointExposureOffsetAdjuster(
        double weight) implements CappedEliminationCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(CappedEliminationCheckpoint item, double value) {
        return value + item.getExposure() * weight;
    }
}
