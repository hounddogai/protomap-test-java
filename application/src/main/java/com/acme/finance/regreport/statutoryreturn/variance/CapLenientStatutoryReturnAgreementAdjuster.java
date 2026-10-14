package com.acme.finance.regreport.statutoryreturn.variance;

public record CapLenientStatutoryReturnAgreementAdjuster(
        double cap) implements LenientStatutoryReturnAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientStatutoryReturnAgreement item, double value) {
        return Math.min(value, cap);
    }
}
