package com.acme.finance.fpna.driver.metric;

public record PercentDriverEstimateAdjuster(double percent) implements DriverEstimateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
