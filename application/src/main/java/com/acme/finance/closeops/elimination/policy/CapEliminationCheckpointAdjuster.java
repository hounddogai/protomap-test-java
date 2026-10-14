package com.acme.finance.closeops.elimination.policy;

public record CapEliminationCheckpointAdjuster(double cap) implements EliminationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
