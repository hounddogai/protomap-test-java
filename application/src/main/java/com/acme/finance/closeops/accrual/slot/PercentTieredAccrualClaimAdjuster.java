package com.acme.finance.closeops.accrual.slot;

public record PercentTieredAccrualClaimAdjuster(double percent) implements TieredAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredAccrualClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
