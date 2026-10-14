package com.acme.finance.fpna.driver.window;

public record DriverExceptionCeilingOffsetAdjuster(double weight) implements DriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(DriverException item, double value) {
        return value + item.getCeiling() * weight;
    }
}
