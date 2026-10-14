package com.acme.finance.spendctl.spendlimit.bundle;

public record CapDefaultSpendLimitClaimAdjuster(double cap) implements DefaultSpendLimitClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultSpendLimitClaim item, double value) {
        return Math.min(value, cap);
    }
}
