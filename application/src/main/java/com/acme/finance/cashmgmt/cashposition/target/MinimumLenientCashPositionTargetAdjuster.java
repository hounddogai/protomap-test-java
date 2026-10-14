package com.acme.finance.cashmgmt.cashposition.target;

public record MinimumLenientCashPositionTargetAdjuster(double minimum) implements LenientCashPositionTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientCashPositionTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
