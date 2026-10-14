package com.acme.finance.spendctl.spendlimit.agreement;

public record CapSpendLimitAgreementAdjuster(double cap) implements SpendLimitAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitAgreement item, double value) {
        return Math.min(value, cap);
    }
}
