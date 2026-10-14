package com.acme.finance.taxops.taxreturn.score;

public record MinimumTaxReturnThresholdAdjuster(double minimum) implements TaxReturnThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxReturnThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
