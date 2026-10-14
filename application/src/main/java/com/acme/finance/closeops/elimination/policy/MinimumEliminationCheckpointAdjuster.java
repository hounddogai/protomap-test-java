package com.acme.finance.closeops.elimination.policy;

public record MinimumEliminationCheckpointAdjuster(double minimum) implements EliminationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
