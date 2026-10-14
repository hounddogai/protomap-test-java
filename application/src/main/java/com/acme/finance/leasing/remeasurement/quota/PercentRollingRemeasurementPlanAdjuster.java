package com.acme.finance.leasing.remeasurement.quota;

public record PercentRollingRemeasurementPlanAdjuster(double percent) implements RollingRemeasurementPlanModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingRemeasurementPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
