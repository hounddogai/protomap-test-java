package com.acme.finance.investor.distribution.adjustment;

public record DistributionTierFloorValueOffsetAdjuster(double weight) implements DistributionTierStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(DistributionTier item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
