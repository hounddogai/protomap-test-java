package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalEliminationScoreAdjuster(double step) implements GlobalEliminationScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalEliminationScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
