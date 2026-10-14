package com.acme.finance.leasing.lease.manifest;

public record PercentManualLeaseManifestAdjuster(double percent) implements ManualLeaseManifestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualLeaseManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
