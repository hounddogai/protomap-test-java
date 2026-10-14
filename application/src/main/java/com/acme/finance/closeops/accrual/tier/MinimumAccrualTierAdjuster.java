package com.acme.finance.closeops.accrual.tier;

public record MinimumAccrualTierAdjuster(double minimum) implements AccrualTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
