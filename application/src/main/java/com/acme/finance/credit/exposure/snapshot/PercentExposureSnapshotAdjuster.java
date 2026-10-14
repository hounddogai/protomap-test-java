package com.acme.finance.credit.exposure.snapshot;

public record PercentExposureSnapshotAdjuster(double percent) implements ExposureSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
