package com.acme.finance.leasing.remeasurement.quota;

public record RemeasurementQuotaExposureOffsetAdjuster(double weight) implements RemeasurementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(RemeasurementQuota item, double value) {
        return value + item.getExposure() * weight;
    }
}
