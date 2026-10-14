package com.acme.finance.cashmgmt.cashposition.request;

public record MinimumPendingCashPositionRequestAdjuster(double minimum) implements PendingCashPositionRequestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingCashPositionRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
