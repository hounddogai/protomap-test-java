package com.acme.finance.investor.distribution.rollup;

public record DistributionRollupFxRateOffsetAdjuster(double weight) implements DistributionRollupFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(DistributionRollup item, double value) {
        return value + item.getFxRate() * weight;
    }
}
