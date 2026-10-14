package com.acme.finance.investor.distribution.profile;

public record AdaptiveDistributionCheckpointFxRateOffsetAdjuster(
        double weight) implements AdaptiveDistributionCheckpointStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(AdaptiveDistributionCheckpoint item, double value) {
        return value + item.getFxRate() * weight;
    }
}
