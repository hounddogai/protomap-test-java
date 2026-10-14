package com.acme.finance.closeops.reconciliation.group;

public record PercentReconciliationManifestAdjuster(double percent) implements ReconciliationManifestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
