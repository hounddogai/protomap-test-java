package com.acme.finance.closeops.periodclose.agreement;

public record CapPeriodCloseAgreementAdjuster(double cap) implements PeriodCloseAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseAgreement item, double value) {
        return Math.min(value, cap);
    }
}
