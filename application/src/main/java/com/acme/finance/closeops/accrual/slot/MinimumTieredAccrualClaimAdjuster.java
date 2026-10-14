package com.acme.finance.closeops.accrual.slot;

public record MinimumTieredAccrualClaimAdjuster(double minimum) implements TieredAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredAccrualClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
