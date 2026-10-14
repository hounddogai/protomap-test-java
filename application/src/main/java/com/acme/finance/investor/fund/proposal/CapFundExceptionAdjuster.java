package com.acme.finance.investor.fund.proposal;

public record CapFundExceptionAdjuster(double cap) implements FundExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundException item, double value) {
        return Math.min(value, cap);
    }
}
