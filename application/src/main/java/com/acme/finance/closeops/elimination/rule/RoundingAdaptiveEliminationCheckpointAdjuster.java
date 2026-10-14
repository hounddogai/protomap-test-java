package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveEliminationCheckpointAdjuster(
        double step) implements AdaptiveEliminationCheckpointFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveEliminationCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
