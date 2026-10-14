package com.acme.finance.cashmgmt.cashposition.preference;

public record PercentCashPositionPreferenceAdjuster(double percent) implements CashPositionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
