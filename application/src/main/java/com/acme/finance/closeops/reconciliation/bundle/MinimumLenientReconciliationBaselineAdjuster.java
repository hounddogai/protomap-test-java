package com.acme.finance.closeops.reconciliation.bundle;

public record MinimumLenientReconciliationBaselineAdjuster(
        double minimum) implements LenientReconciliationBaselineStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientReconciliationBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
