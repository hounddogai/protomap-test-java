package com.acme.finance.cashmgmt.cashposition.request;

public record CapCashPositionTargetAdjuster(double cap) implements CashPositionTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionTarget item, double value) {
        return Math.min(value, cap);
    }
}
