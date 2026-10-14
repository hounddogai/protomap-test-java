package com.acme.finance.credit.exposure.exposuresnapshot;

public record CapScheduledExposureSnapshotAdjuster(double cap) implements ScheduledExposureSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledExposureSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
