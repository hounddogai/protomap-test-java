package com.acme.finance.investor.fund.agreement;

public record CapFundAgreementAdjuster(double cap) implements FundAgreementModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundAgreement item, double value) {
        return Math.min(value, cap);
    }
}
