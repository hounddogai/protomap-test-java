package com.acme.finance.fpna.driver.agreement;

public record PercentDriverAgreementAdjuster(double percent) implements DriverAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
