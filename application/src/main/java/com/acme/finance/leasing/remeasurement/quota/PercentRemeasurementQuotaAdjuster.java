package com.acme.finance.leasing.remeasurement.quota;

public record PercentRemeasurementQuotaAdjuster(double percent) implements RemeasurementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
