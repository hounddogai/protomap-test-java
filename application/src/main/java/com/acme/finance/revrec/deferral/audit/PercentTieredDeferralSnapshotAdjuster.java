package com.acme.finance.revrec.deferral.audit;

public record PercentTieredDeferralSnapshotAdjuster(double percent) implements TieredDeferralSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredDeferralSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
