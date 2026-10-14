package com.acme.finance.spendctl.spendlimit.bundle;

public record DefaultSpendLimitClaimThresholdOffsetAdjuster(double weight) implements DefaultSpendLimitClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(DefaultSpendLimitClaim item, double value) {
        return value + item.getThreshold() * weight;
    }
}
