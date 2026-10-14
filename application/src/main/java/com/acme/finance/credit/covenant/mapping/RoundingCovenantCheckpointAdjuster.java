package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantCheckpointAdjuster(double step) implements CovenantCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
