package com.acme.finance.investor.fund.target;

public record MinimumFundTargetAdjuster(double minimum) implements FundTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
