package com.acme.finance.leasing.renewal.schedule;

public record MinimumRenewalThresholdAdjuster(double minimum) implements RenewalThresholdFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
