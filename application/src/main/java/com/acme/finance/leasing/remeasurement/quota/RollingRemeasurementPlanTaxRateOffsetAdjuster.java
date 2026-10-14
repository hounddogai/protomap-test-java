package com.acme.finance.leasing.remeasurement.quota;

public record RollingRemeasurementPlanTaxRateOffsetAdjuster(double weight) implements RollingRemeasurementPlanModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(RollingRemeasurementPlan item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
