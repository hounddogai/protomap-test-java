package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationScoreAdjuster(double step) implements EliminationScoreModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
