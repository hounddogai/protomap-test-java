package com.acme.finance.leasing.lease.manifest;

public record ManualLeaseManifestWindowDaysOffsetAdjuster(double weight) implements ManualLeaseManifestFactor {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(ManualLeaseManifest item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
