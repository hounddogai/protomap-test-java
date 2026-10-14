package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationCycleAdjuster(double step) implements EliminationCycleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
