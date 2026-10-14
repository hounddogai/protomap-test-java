package com.acme.finance.leasing.renewal.tier;

public record MinimumRenewalAgreementAdjuster(double minimum) implements RenewalAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
