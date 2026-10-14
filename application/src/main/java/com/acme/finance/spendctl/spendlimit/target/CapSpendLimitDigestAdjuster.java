package com.acme.finance.spendctl.spendlimit.target;

public record CapSpendLimitDigestAdjuster(double cap) implements SpendLimitDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitDigest item, double value) {
        return Math.min(value, cap);
    }
}
