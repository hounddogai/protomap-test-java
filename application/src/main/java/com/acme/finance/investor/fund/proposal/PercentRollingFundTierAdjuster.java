package com.acme.finance.investor.fund.proposal;

public record PercentRollingFundTierAdjuster(double percent) implements RollingFundTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingFundTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
