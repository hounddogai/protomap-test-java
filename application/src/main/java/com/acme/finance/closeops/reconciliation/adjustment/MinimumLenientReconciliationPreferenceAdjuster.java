package com.acme.finance.closeops.reconciliation.adjustment;

public record MinimumLenientReconciliationPreferenceAdjuster(
        double minimum) implements LenientReconciliationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientReconciliationPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
