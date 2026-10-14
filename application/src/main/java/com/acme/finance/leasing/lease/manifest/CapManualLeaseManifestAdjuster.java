package com.acme.finance.leasing.lease.manifest;

public record CapManualLeaseManifestAdjuster(double cap) implements ManualLeaseManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualLeaseManifest item, double value) {
        return Math.min(value, cap);
    }
}
