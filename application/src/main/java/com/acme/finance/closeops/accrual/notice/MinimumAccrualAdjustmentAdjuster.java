package com.acme.finance.closeops.accrual.notice;

public record MinimumAccrualAdjustmentAdjuster(double minimum) implements AccrualAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
