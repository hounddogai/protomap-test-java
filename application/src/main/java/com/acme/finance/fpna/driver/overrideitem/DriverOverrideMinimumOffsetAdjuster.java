package com.acme.finance.fpna.driver.overrideitem;

public record DriverOverrideMinimumOffsetAdjuster(double weight) implements DriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(DriverOverride item, double value) {
        return value + item.getMinimum() * weight;
    }
}
