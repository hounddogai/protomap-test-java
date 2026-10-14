package com.acme.finance.spendctl.spendlimit.digest;

public record MinimumPrimarySpendLimitDigestAdjuster(double minimum) implements PrimarySpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimarySpendLimitDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
