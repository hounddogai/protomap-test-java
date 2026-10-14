package com.acme.finance.closeops.elimination.rule;

public record AdaptiveEliminationCheckpointRateOffsetAdjuster(
        double weight) implements AdaptiveEliminationCheckpointFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(AdaptiveEliminationCheckpoint item, double value) {
        return value + item.getRate() * weight;
    }
}
