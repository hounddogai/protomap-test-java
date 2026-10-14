package com.acme.finance.leasing.remeasurement.quota;

public record CapRollingRemeasurementPlanAdjuster(double cap) implements RollingRemeasurementPlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRemeasurementPlan item, double value) {
        return Math.min(value, cap);
    }
}
