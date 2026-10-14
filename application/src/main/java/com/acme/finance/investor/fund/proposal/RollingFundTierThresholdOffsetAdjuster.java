package com.acme.finance.investor.fund.proposal;

public record RollingFundTierThresholdOffsetAdjuster(double weight) implements RollingFundTierModifier {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(RollingFundTier item, double value) {
        return value + item.getThreshold() * weight;
    }
}
