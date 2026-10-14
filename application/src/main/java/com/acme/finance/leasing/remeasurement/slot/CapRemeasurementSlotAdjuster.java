package com.acme.finance.leasing.remeasurement.slot;

public record CapRemeasurementSlotAdjuster(double cap) implements RemeasurementSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementSlot item, double value) {
        return Math.min(value, cap);
    }
}
