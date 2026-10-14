package com.acme.finance.leasing.remeasurement.rule;

public record RemeasurementDigestStartsAtOffsetAdjuster(double weight) implements RemeasurementDigestFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(RemeasurementDigest item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
