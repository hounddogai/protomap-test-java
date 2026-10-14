package com.acme.finance.cashmgmt.cashposition.segment;

public record MinimumScheduledCashPositionBundleAdjuster(double minimum) implements ScheduledCashPositionBundleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledCashPositionBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
