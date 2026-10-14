package com.acme.finance.closeops.elimination.entry;

public record MinimumCappedEliminationCheckpointAdjuster(double minimum) implements CappedEliminationCheckpointStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedEliminationCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
