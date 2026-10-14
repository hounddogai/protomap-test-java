package com.acme.finance.cashmgmt.cashposition.agreement;

public record CapScheduledCashPositionAgreementAdjuster(double cap) implements ScheduledCashPositionAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledCashPositionAgreement item, double value) {
        return Math.min(value, cap);
    }
}
