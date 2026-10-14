package com.acme.finance.leasing.renewal.assignment;

public record MinimumRenewalMetricAdjuster(double minimum) implements RenewalMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
