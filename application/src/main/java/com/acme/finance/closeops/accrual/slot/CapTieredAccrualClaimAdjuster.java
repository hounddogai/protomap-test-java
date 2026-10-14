package com.acme.finance.closeops.accrual.slot;

public record CapTieredAccrualClaimAdjuster(double cap) implements TieredAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredAccrualClaim item, double value) {
        return Math.min(value, cap);
    }
}
