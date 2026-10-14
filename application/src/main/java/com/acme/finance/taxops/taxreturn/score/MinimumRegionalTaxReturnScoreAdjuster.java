package com.acme.finance.taxops.taxreturn.score;

public record MinimumRegionalTaxReturnScoreAdjuster(double minimum) implements RegionalTaxReturnScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalTaxReturnScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
