package com.acme.finance.leasing.remeasurement.agreement;

public record PercentRemeasurementAgreementAdjuster(double percent) implements RemeasurementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
