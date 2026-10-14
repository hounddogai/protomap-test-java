package com.acme.finance.investor.fund.proposal;

public record CapRollingFundTierAdjuster(double cap) implements RollingFundTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingFundTier item, double value) {
        return Math.min(value, cap);
    }
}
