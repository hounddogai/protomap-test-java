package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record RemeasurementDraftUpdatedAtOffsetAdjuster(double weight) implements RemeasurementDraftFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(RemeasurementDraft item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
