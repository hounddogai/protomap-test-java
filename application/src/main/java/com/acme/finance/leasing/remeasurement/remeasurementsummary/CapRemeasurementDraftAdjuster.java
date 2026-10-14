package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record CapRemeasurementDraftAdjuster(double cap) implements RemeasurementDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementDraft item, double value) {
        return Math.min(value, cap);
    }
}
