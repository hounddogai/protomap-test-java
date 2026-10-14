package com.acme.finance.closeops.accrual.assignment;

public record MinimumRollingAccrualClaimAdjuster(double minimum) implements RollingAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingAccrualClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
