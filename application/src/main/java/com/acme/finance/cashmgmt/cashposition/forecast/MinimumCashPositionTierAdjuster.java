package com.acme.finance.cashmgmt.cashposition.forecast;

public record MinimumCashPositionTierAdjuster(double minimum) implements CashPositionTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
