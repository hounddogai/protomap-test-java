package com.acme.finance.investor.fund.budget;

public record CapFundEntryAdjuster(double cap) implements FundEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundEntry item, double value) {
        return Math.min(value, cap);
    }
}
