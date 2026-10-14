package com.acme.finance.investor.fund.target;

public record CapFundTargetAdjuster(double cap) implements FundTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundTarget item, double value) {
        return Math.min(value, cap);
    }
}
