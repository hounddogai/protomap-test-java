package com.acme.finance.revrec.deferral.audit;

public record MinimumTieredDeferralSnapshotAdjuster(double minimum) implements TieredDeferralSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredDeferralSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
