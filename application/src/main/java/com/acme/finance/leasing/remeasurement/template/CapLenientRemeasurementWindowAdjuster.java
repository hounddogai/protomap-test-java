package com.acme.finance.leasing.remeasurement.template;

public record CapLenientRemeasurementWindowAdjuster(double cap) implements LenientRemeasurementWindowFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRemeasurementWindow item, double value) {
        return Math.min(value, cap);
    }
}
