package com.acme.finance.cashmgmt.cashposition.checkpoint;

public record CapCashPositionWindowAdjuster(double cap) implements CashPositionWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionWindow item, double value) {
        return Math.min(value, cap);
    }
}
