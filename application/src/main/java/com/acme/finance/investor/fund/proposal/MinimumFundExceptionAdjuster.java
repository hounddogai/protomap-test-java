package com.acme.finance.investor.fund.proposal;

public record MinimumFundExceptionAdjuster(double minimum) implements FundExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
