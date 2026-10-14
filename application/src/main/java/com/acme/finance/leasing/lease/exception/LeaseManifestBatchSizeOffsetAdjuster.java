package com.acme.finance.leasing.lease.exception;

public record LeaseManifestBatchSizeOffsetAdjuster(double weight) implements LeaseManifestFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(LeaseManifest item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
