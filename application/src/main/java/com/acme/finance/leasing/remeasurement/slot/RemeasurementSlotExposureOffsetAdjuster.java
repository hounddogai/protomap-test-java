package com.acme.finance.leasing.remeasurement.slot;

public record RemeasurementSlotExposureOffsetAdjuster(double weight) implements RemeasurementSlotStep {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(RemeasurementSlot item, double value) {
        return value + item.getExposure() * weight;
    }
}
