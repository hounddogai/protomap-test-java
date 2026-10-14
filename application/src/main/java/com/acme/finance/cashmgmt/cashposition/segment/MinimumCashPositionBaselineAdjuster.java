package com.acme.finance.cashmgmt.cashposition.segment;

public record MinimumCashPositionBaselineAdjuster(double minimum) implements CashPositionBaselineFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
