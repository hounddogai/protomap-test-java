package com.acme.finance.spendctl.spendlimit.digest;

public record MinimumFallbackSpendLimitDigestAdjuster(double minimum) implements FallbackSpendLimitDigestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackSpendLimitDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
