package com.acme.finance.fpna.driver.overrideitem;

public record PercentDriverOverrideAdjuster(double percent) implements DriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
