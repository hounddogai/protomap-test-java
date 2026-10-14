package com.acme.finance.regreport.filing.profile;

public record ManualFilingTierThresholdOffsetAdjuster(double weight) implements ManualFilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(ManualFilingTier item, double value) {
        return value + item.getThreshold() * weight;
    }
}
