package com.acme.finance.taxops.filing.tier;

public record MinimumFilingTierAdjuster(double minimum) implements FilingTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
