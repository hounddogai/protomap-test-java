package com.acme.finance.credit.exposure.snapshot;

public record MinimumExposureSnapshotAdjuster(double minimum) implements ExposureSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
