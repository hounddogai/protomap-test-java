package com.acme.finance.spendctl.spendlimit.digest;

public record CapFallbackSpendLimitDigestAdjuster(double cap) implements FallbackSpendLimitDigestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackSpendLimitDigest item, double value) {
        return Math.min(value, cap);
    }
}
