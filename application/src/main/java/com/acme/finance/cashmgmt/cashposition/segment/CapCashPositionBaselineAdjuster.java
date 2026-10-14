package com.acme.finance.cashmgmt.cashposition.segment;

public record CapCashPositionBaselineAdjuster(double cap) implements CashPositionBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionBaseline item, double value) {
        return Math.min(value, cap);
    }
}
