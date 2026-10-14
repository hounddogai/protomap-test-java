package com.acme.finance.leasing.remeasurement.slot;

public record PercentRemeasurementSlotAdjuster(double percent) implements RemeasurementSlotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
