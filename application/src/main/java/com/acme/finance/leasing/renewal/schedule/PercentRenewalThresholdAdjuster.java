package com.acme.finance.leasing.renewal.schedule;

public record PercentRenewalThresholdAdjuster(double percent) implements RenewalThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
