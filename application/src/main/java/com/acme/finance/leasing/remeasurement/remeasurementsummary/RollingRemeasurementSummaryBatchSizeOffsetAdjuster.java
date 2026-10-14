package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record RollingRemeasurementSummaryBatchSizeOffsetAdjuster(
        double weight) implements RollingRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(RollingRemeasurementSummary item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
