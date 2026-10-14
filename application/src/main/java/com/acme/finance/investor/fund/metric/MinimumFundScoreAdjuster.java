package com.acme.finance.investor.fund.metric;

public record MinimumFundScoreAdjuster(double minimum) implements FundScoreStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
