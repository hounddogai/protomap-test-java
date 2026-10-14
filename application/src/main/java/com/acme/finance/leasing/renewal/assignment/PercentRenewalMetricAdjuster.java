package com.acme.finance.leasing.renewal.assignment;

public record PercentRenewalMetricAdjuster(double percent) implements RenewalMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
