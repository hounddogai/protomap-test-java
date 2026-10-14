package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalTaxReturnScoreAdjuster(double step) implements RegionalTaxReturnScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalTaxReturnScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
