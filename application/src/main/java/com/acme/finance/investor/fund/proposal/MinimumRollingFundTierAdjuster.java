package com.acme.finance.investor.fund.proposal;

public record MinimumRollingFundTierAdjuster(double minimum) implements RollingFundTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingFundTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
