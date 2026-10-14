package com.acme.finance.leasing.remeasurement.rollup;

public record RemeasurementRollupCeilingOffsetAdjuster(double weight) implements RemeasurementRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(RemeasurementRollup item, double value) {
        return value + item.getCeiling() * weight;
    }
}
