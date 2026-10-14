package com.acme.finance.leasing.remeasurement.allocation;

public record CapRemeasurementBudgetAdjuster(double cap) implements RemeasurementBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementBudget item, double value) {
        return Math.min(value, cap);
    }
}
