package com.acme.finance.leasing.remeasurement.policy;

public record PercentRemeasurementPolicyAdjuster(double percent) implements RemeasurementPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
