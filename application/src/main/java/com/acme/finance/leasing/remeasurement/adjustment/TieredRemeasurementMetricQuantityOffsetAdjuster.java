package com.acme.finance.leasing.remeasurement.adjustment;

public record TieredRemeasurementMetricQuantityOffsetAdjuster(
        double weight) implements TieredRemeasurementMetricModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(TieredRemeasurementMetric item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
