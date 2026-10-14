package com.acme.finance.closeops.accrual.notice;

public record MinimumAccrualWindowAdjuster(double minimum) implements AccrualWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
