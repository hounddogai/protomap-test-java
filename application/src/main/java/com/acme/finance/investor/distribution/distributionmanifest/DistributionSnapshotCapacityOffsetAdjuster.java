package com.acme.finance.investor.distribution.distributionmanifest;

public record DistributionSnapshotCapacityOffsetAdjuster(double weight) implements DistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(DistributionSnapshot item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
