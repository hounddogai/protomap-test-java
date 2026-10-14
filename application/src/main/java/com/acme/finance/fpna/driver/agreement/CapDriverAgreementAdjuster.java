package com.acme.finance.fpna.driver.agreement;

public record CapDriverAgreementAdjuster(double cap) implements DriverAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverAgreement item, double value) {
        return Math.min(value, cap);
    }
}
