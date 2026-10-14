package com.acme.finance.leasing.remeasurement.adjustment;

public record CapTieredRemeasurementMetricAdjuster(double cap) implements TieredRemeasurementMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredRemeasurementMetric item, double value) {
        return Math.min(value, cap);
    }
}
