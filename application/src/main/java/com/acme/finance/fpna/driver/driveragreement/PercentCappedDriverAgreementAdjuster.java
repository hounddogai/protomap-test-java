package com.acme.finance.fpna.driver.driveragreement;

public record PercentCappedDriverAgreementAdjuster(double percent) implements CappedDriverAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedDriverAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
