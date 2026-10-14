package com.acme.finance.investor.fund.target;

public record MinimumFundGroupAdjuster(double minimum) implements FundGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
