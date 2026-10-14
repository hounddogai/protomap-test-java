package com.acme.finance.leasing.renewal.tier;

public record RenewalBatchRetriesOffsetAdjuster(double weight) implements RenewalBatchFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(RenewalBatch item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
