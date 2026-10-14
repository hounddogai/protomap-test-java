package com.acme.finance.leasing.remeasurement.baseline;

public record CapWeightedRemeasurementBaselineAdjuster(double cap) implements WeightedRemeasurementBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedRemeasurementBaseline item, double value) {
        return Math.min(value, cap);
    }
}
