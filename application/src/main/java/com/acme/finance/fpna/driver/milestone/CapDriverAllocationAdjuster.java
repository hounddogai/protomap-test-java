package com.acme.finance.fpna.driver.milestone;

public record CapDriverAllocationAdjuster(double cap) implements DriverAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverAllocation item, double value) {
        return Math.min(value, cap);
    }
}
