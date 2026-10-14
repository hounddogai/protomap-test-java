package com.acme.finance.leasing.remeasurement.quota;

public record CapRemeasurementQuotaAdjuster(double cap) implements RemeasurementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementQuota item, double value) {
        return Math.min(value, cap);
    }
}
