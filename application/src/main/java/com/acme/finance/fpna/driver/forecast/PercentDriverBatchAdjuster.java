package com.acme.finance.fpna.driver.forecast;

public record PercentDriverBatchAdjuster(double percent) implements DriverBatchStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
