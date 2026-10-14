package com.acme.finance.investor.fund.summary;

public record MinimumFundWindowAdjuster(double minimum) implements FundWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
