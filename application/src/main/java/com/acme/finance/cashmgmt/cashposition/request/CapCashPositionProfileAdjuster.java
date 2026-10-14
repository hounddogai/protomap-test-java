package com.acme.finance.cashmgmt.cashposition.request;

public record CapCashPositionProfileAdjuster(double cap) implements CashPositionProfileFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionProfile item, double value) {
        return Math.min(value, cap);
    }
}
