package com.acme.finance.closeops.accrual.slot;

public record PercentPendingAccrualManifestAdjuster(double percent) implements PendingAccrualManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAccrualManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
