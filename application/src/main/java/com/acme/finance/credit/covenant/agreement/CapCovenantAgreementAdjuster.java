package com.acme.finance.credit.covenant.agreement;

public record CapCovenantAgreementAdjuster(double cap) implements CovenantAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CovenantAgreement item, double value) {
        return Math.min(value, cap);
    }
}
