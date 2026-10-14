package com.acme.finance.taxops.taxreturn.assignment;

public record CapTaxReturnAgreementAdjuster(double cap) implements TaxReturnAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnAgreement item, double value) {
        return Math.min(value, cap);
    }
}
