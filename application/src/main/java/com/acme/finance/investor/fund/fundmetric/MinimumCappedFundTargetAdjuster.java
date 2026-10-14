package com.acme.finance.investor.fund.fundmetric;

public record MinimumCappedFundTargetAdjuster(double minimum) implements CappedFundTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedFundTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
