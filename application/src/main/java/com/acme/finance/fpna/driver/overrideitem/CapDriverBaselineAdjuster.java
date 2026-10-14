package com.acme.finance.fpna.driver.overrideitem;

public record CapDriverBaselineAdjuster(double cap) implements DriverBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverBaseline item, double value) {
        return Math.min(value, cap);
    }
}
