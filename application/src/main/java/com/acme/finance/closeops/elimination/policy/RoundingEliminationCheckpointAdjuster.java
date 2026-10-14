package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationCheckpointAdjuster(double step) implements EliminationCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
