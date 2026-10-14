package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationTargetAdjuster(double step) implements EliminationTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
