package com.acme.finance.cashmgmt.cashposition.preference;

public record MinimumCashPositionPreferenceAdjuster(double minimum) implements CashPositionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
