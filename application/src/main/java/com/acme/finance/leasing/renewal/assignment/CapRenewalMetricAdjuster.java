package com.acme.finance.leasing.renewal.assignment;

public record CapRenewalMetricAdjuster(double cap) implements RenewalMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalMetric item, double value) {
        return Math.min(value, cap);
    }
}
