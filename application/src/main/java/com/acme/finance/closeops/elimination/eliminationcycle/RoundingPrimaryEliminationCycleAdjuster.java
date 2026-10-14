package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryEliminationCycleAdjuster(double step) implements PrimaryEliminationCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryEliminationCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
