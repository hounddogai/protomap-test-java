package com.acme.finance.closeops.elimination.rule;

public record MinimumAdaptiveEliminationCheckpointAdjuster(
        double minimum) implements AdaptiveEliminationCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveEliminationCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
