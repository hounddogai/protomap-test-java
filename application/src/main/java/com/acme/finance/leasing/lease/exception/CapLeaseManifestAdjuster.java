package com.acme.finance.leasing.lease.exception;

public record CapLeaseManifestAdjuster(double cap) implements LeaseManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseManifest item, double value) {
        return Math.min(value, cap);
    }
}
