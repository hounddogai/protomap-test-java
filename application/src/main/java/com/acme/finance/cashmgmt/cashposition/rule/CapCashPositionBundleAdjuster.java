package com.acme.finance.cashmgmt.cashposition.rule;

public record CapCashPositionBundleAdjuster(double cap) implements CashPositionBundleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionBundle item, double value) {
        return Math.min(value, cap);
    }
}
