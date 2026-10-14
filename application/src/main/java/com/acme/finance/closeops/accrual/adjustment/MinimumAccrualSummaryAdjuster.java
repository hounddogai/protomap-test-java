package com.acme.finance.closeops.accrual.adjustment;

public record MinimumAccrualSummaryAdjuster(double minimum) implements AccrualSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
