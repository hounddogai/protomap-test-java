package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationRollupAdjuster(double step) implements EliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
