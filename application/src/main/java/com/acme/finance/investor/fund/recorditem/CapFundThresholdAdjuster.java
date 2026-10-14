package com.acme.finance.investor.fund.recorditem;

public record CapFundThresholdAdjuster(double cap) implements FundThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundThreshold item, double value) {
        return Math.min(value, cap);
    }
}
