package com.acme.finance.leasing.remeasurement.plan;

public record StrictRemeasurementPlanExpiresAtOffsetAdjuster(double weight) implements StrictRemeasurementPlanFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(StrictRemeasurementPlan item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
