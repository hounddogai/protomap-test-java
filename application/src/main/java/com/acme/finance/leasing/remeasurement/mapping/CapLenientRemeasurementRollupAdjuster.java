package com.acme.finance.leasing.remeasurement.mapping;

public record CapLenientRemeasurementRollupAdjuster(double cap) implements LenientRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRemeasurementRollup item, double value) {
        return Math.min(value, cap);
    }
}
