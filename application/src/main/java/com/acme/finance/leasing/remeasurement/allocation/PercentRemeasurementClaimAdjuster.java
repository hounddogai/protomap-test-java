package com.acme.finance.leasing.remeasurement.allocation;

public record PercentRemeasurementClaimAdjuster(double percent) implements RemeasurementClaimStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
