package com.acme.finance.taxops.taxreturn.profile;

public record CapDefaultTaxReturnAgreementAdjuster(double cap) implements DefaultTaxReturnAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultTaxReturnAgreement item, double value) {
        return Math.min(value, cap);
    }
}
