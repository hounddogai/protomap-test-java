package com.acme.finance.investor.fund.mapping;

public record MinimumFundBaselineAdjuster(double minimum) implements FundBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
