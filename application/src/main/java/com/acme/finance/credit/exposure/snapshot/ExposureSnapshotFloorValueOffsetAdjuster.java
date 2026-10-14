package com.acme.finance.credit.exposure.snapshot;

public record ExposureSnapshotFloorValueOffsetAdjuster(double weight) implements ExposureSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(ExposureSnapshot item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
