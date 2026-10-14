package com.acme.finance.investor.distribution.distributionmanifest;

public record CapDistributionSnapshotAdjuster(double cap) implements DistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DistributionSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
