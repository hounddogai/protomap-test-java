package com.acme.finance.fpna.driver.metric;

public record CapDriverEstimateAdjuster(double cap) implements DriverEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverEstimate item, double value) {
        return Math.min(value, cap);
    }
}
