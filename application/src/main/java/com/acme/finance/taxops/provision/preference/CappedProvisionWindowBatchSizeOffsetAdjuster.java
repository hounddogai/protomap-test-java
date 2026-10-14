package com.acme.finance.taxops.provision.preference;

public record CappedProvisionWindowBatchSizeOffsetAdjuster(double weight) implements CappedProvisionWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(CappedProvisionWindow item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
