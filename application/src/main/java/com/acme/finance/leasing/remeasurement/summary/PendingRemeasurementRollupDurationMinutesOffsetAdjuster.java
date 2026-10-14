package com.acme.finance.leasing.remeasurement.summary;

public record PendingRemeasurementRollupDurationMinutesOffsetAdjuster(
        double weight) implements PendingRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PendingRemeasurementRollup item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
