package com.acme.finance.investor.distribution.adjustment;

public record DistributionBundleRateOffsetAdjuster(double weight) implements DistributionBundleStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(DistributionBundle item, double value) {
        return value + item.getRate() * weight;
    }
}
