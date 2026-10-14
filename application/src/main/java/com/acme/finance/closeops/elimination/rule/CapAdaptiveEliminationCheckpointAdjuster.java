package com.acme.finance.closeops.elimination.rule;

public record CapAdaptiveEliminationCheckpointAdjuster(double cap) implements AdaptiveEliminationCheckpointFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveEliminationCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
