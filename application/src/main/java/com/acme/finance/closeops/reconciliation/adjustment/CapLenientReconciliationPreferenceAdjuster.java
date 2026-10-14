package com.acme.finance.closeops.reconciliation.adjustment;

public record CapLenientReconciliationPreferenceAdjuster(
        double cap) implements LenientReconciliationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientReconciliationPreference item, double value) {
        return Math.min(value, cap);
    }
}
