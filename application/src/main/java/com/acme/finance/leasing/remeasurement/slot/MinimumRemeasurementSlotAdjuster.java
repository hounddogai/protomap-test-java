package com.acme.finance.leasing.remeasurement.slot;

public record MinimumRemeasurementSlotAdjuster(double minimum) implements RemeasurementSlotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
