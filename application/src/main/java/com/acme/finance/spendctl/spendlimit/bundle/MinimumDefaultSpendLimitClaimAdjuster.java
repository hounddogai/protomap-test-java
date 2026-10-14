package com.acme.finance.spendctl.spendlimit.bundle;

public record MinimumDefaultSpendLimitClaimAdjuster(double minimum) implements DefaultSpendLimitClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultSpendLimitClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
