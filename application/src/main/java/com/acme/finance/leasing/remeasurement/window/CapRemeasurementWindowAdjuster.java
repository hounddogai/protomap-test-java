package com.acme.finance.leasing.remeasurement.window;

public record CapRemeasurementWindowAdjuster(double cap) implements RemeasurementWindowModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementWindow item, double value) {
        return Math.min(value, cap);
    }
}
