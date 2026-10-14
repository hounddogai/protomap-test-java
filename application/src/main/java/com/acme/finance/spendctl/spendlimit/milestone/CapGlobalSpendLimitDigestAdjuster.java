package com.acme.finance.spendctl.spendlimit.milestone;

public record CapGlobalSpendLimitDigestAdjuster(double cap) implements GlobalSpendLimitDigestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalSpendLimitDigest item, double value) {
        return Math.min(value, cap);
    }
}
