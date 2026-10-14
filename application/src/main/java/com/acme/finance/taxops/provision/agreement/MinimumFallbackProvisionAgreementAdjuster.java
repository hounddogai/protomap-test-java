package com.acme.finance.taxops.provision.agreement;

public record MinimumFallbackProvisionAgreementAdjuster(double minimum) implements FallbackProvisionAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackProvisionAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
