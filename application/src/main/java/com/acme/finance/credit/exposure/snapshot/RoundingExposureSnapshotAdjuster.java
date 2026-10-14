package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureSnapshotAdjuster(double step) implements ExposureSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
