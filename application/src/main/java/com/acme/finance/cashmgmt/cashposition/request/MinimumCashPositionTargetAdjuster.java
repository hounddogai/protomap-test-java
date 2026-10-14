package com.acme.finance.cashmgmt.cashposition.request;

public record MinimumCashPositionTargetAdjuster(double minimum) implements CashPositionTargetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
