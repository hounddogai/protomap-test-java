package com.acme.finance.investor.fund.mapping;

public record CapFundBaselineAdjuster(double cap) implements FundBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundBaseline item, double value) {
        return Math.min(value, cap);
    }
}
