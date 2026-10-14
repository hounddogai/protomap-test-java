package com.acme.finance.cashmgmt.cashposition.positionquota;

public record MinimumBatchedCashPositionRequestAdjuster(double minimum) implements BatchedCashPositionRequestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedCashPositionRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
