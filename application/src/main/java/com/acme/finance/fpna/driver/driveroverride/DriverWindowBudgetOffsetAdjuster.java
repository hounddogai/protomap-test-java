package com.acme.finance.fpna.driver.driveroverride;

public record DriverWindowBudgetOffsetAdjuster(double weight) implements DriverWindowStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(DriverWindow item, double value) {
        return value + item.getBudget() * weight;
    }
}
