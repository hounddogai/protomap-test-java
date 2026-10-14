package com.acme.finance.investor.fund.target;

public record CapFundGroupAdjuster(double cap) implements FundGroupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundGroup item, double value) {
        return Math.min(value, cap);
    }
}
