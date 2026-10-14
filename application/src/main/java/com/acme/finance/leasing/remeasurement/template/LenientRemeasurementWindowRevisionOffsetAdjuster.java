package com.acme.finance.leasing.remeasurement.template;

public record LenientRemeasurementWindowRevisionOffsetAdjuster(
        double weight) implements LenientRemeasurementWindowFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(LenientRemeasurementWindow item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
