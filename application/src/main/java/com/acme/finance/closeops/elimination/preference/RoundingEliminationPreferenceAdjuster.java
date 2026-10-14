package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationPreferenceAdjuster(double step) implements EliminationPreferenceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
