package com.acme.finance.taxops.provision.summary;

public record ProvisionEstimateRetriesOffsetAdjuster(double weight) implements ProvisionEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ProvisionEstimate item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
