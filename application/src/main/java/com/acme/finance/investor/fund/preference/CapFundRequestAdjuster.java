package com.acme.finance.investor.fund.preference;

public record CapFundRequestAdjuster(double cap) implements FundRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundRequest item, double value) {
        return Math.min(value, cap);
    }
}
