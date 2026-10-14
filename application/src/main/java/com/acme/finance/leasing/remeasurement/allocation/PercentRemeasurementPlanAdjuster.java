package com.acme.finance.leasing.remeasurement.allocation;

public record PercentRemeasurementPlanAdjuster(double percent) implements RemeasurementPlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
