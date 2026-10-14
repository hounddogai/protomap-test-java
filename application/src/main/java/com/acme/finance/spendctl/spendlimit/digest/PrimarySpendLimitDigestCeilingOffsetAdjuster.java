package com.acme.finance.spendctl.spendlimit.digest;

public record PrimarySpendLimitDigestCeilingOffsetAdjuster(double weight) implements PrimarySpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(PrimarySpendLimitDigest item, double value) {
        return value + item.getCeiling() * weight;
    }
}
