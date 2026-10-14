package com.acme.finance.fpna.driver.overrideitem;

public record PercentDriverBaselineAdjuster(double percent) implements DriverBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
