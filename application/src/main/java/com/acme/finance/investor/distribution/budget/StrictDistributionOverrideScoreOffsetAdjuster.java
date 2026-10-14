package com.acme.finance.investor.distribution.budget;

public record StrictDistributionOverrideScoreOffsetAdjuster(double weight) implements StrictDistributionOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(StrictDistributionOverride item, double value) {
        return value + item.getScore() * weight;
    }
}
