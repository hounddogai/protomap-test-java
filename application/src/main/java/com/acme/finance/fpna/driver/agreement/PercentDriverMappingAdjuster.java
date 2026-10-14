package com.acme.finance.fpna.driver.agreement;

public record PercentDriverMappingAdjuster(double percent) implements DriverMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
