package com.acme.finance.closeops.reconciliation.group;

public record CapReconciliationManifestAdjuster(double cap) implements ReconciliationManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationManifest item, double value) {
        return Math.min(value, cap);
    }
}
