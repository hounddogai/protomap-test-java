package com.acme.finance.revrec.billing.billingsnapshot;

public record PercentLegacyBillingSnapshotAdjuster(double percent) implements LegacyBillingSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyBillingSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
