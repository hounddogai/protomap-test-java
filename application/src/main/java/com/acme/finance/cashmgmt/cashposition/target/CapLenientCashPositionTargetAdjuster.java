package com.acme.finance.cashmgmt.cashposition.target;

public record CapLenientCashPositionTargetAdjuster(double cap) implements LenientCashPositionTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientCashPositionTarget item, double value) {
        return Math.min(value, cap);
    }
}
