package com.acme.finance.fpna.driver.driveragreement;

public record CapCappedDriverAgreementAdjuster(double cap) implements CappedDriverAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedDriverAgreement item, double value) {
        return Math.min(value, cap);
    }
}
