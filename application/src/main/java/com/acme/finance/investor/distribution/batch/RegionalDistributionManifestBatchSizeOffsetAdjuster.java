package com.acme.finance.investor.distribution.batch;

public record RegionalDistributionManifestBatchSizeOffsetAdjuster(
        double weight) implements RegionalDistributionManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(RegionalDistributionManifest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
