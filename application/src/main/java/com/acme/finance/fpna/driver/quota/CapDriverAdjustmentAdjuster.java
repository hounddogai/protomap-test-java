package com.acme.finance.fpna.driver.quota;

public record CapDriverAdjustmentAdjuster(double cap) implements DriverAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
