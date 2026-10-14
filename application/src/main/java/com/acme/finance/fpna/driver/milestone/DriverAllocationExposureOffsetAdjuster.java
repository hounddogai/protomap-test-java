package com.acme.finance.fpna.driver.milestone;

public record DriverAllocationExposureOffsetAdjuster(double weight) implements DriverAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(DriverAllocation item, double value) {
        return value + item.getExposure() * weight;
    }
}
