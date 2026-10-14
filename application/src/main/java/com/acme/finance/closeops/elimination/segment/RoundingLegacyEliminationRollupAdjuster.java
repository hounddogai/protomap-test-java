package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyEliminationRollupAdjuster(double step) implements LegacyEliminationRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyEliminationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
