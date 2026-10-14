package com.acme.finance.closeops.accrual.assignment;

public record PercentRollingAccrualClaimAdjuster(double percent) implements RollingAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingAccrualClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
