package com.acme.finance.fpna.driver.window;

public record CapDriverExceptionAdjuster(double cap) implements DriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverException item, double value) {
        return Math.min(value, cap);
    }
}
