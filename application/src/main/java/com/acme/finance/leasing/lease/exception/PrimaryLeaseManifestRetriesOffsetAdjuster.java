package com.acme.finance.leasing.lease.exception;

public record PrimaryLeaseManifestRetriesOffsetAdjuster(double weight) implements PrimaryLeaseManifestStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(PrimaryLeaseManifest item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
