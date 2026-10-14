package com.acme.finance.leasing.remeasurement.policy;

public record RemeasurementSummaryScoreOffsetAdjuster(double weight) implements RemeasurementSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(RemeasurementSummary item, double value) {
        return value + item.getScore() * weight;
    }
}
