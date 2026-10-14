package com.acme.finance.investor.distribution.adjustment;

public record DistributionRecordRetriesOffsetAdjuster(double weight) implements DistributionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(DistributionRecord item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
