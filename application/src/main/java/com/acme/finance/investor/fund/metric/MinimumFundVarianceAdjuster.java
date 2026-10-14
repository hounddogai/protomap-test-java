package com.acme.finance.investor.fund.metric;

public record MinimumFundVarianceAdjuster(double minimum) implements FundVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
