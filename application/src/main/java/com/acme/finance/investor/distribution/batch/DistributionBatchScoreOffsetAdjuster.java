package com.acme.finance.investor.distribution.batch;

public record DistributionBatchScoreOffsetAdjuster(double weight) implements DistributionBatchStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(DistributionBatch item, double value) {
        return value + item.getScore() * weight;
    }
}
