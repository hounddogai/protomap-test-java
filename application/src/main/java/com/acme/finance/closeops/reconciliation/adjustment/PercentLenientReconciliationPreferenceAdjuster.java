package com.acme.finance.closeops.reconciliation.adjustment;

public record PercentLenientReconciliationPreferenceAdjuster(
        double percent) implements LenientReconciliationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientReconciliationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
