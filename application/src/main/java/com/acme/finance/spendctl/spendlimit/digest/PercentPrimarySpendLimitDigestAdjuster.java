package com.acme.finance.spendctl.spendlimit.digest;

public record PercentPrimarySpendLimitDigestAdjuster(double percent) implements PrimarySpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimarySpendLimitDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
