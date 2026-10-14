package com.acme.finance.leasing.remeasurement.agreement;

public record RemeasurementAgreementVersionOffsetAdjuster(double weight) implements RemeasurementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(RemeasurementAgreement item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
