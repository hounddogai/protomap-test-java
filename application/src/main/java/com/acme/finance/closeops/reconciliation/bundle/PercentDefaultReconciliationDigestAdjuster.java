package com.acme.finance.closeops.reconciliation.bundle;

public record PercentDefaultReconciliationDigestAdjuster(double percent) implements DefaultReconciliationDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultReconciliationDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
