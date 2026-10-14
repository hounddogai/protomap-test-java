package com.acme.finance.cashmgmt.cashposition.exception;

public record MinimumCashPositionAdjustmentAdjuster(double minimum) implements CashPositionAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
