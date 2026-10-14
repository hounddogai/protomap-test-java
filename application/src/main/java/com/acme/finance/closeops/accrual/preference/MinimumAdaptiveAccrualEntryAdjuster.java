package com.acme.finance.closeops.accrual.preference;

public record MinimumAdaptiveAccrualEntryAdjuster(double minimum) implements AdaptiveAccrualEntryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveAccrualEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
