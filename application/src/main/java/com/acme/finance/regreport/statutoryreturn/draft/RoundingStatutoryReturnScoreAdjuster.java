package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnScoreAdjuster(double step) implements StatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
