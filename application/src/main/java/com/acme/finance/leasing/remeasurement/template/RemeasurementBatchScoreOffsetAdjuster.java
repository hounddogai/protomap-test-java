package com.acme.finance.leasing.remeasurement.template;

public record RemeasurementBatchScoreOffsetAdjuster(double weight) implements RemeasurementBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(RemeasurementBatch item, double value) {
        return value + item.getScore() * weight;
    }
}
