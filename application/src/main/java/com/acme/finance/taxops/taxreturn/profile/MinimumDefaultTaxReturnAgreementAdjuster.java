package com.acme.finance.taxops.taxreturn.profile;

public record MinimumDefaultTaxReturnAgreementAdjuster(double minimum) implements DefaultTaxReturnAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultTaxReturnAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
