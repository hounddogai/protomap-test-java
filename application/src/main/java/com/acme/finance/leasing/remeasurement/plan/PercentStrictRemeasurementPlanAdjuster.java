package com.acme.finance.leasing.remeasurement.plan;

public record PercentStrictRemeasurementPlanAdjuster(double percent) implements StrictRemeasurementPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictRemeasurementPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
