package com.acme.finance.fpna.driver.agreement;

public record MinimumDriverAgreementAdjuster(double minimum) implements DriverAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
