package com.acme.finance.investor.fund.preference;

public record MinimumFundRequestAdjuster(double minimum) implements FundRequestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
