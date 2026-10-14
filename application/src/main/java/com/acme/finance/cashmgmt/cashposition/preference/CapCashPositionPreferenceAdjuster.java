package com.acme.finance.cashmgmt.cashposition.preference;

public record CapCashPositionPreferenceAdjuster(double cap) implements CashPositionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionPreference item, double value) {
        return Math.min(value, cap);
    }
}
