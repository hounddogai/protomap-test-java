package com.acme.finance.cashmgmt.cashposition.request;

public record MinimumCashPositionRequestAdjuster(double minimum) implements CashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
