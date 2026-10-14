package com.acme.finance.closeops.reconciliation.bundle;

public record MinimumDefaultReconciliationDigestAdjuster(double minimum) implements DefaultReconciliationDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultReconciliationDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
