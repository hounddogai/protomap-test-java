package com.acme.finance.leasing.remeasurement.allocation;

public record MinimumRemeasurementClaimAdjuster(double minimum) implements RemeasurementClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
