package com.acme.finance.leasing.remeasurement.rollup;

public record CapRemeasurementScheduleAdjuster(double cap) implements RemeasurementScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementSchedule item, double value) {
        return Math.min(value, cap);
    }
}
